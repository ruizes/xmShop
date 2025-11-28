package com.xmlvhy.shop.service.impl;

import com.xmlvhy.shop.common.constant.OrderConstant;
import com.xmlvhy.shop.common.constant.WxPayConfig;
import com.xmlvhy.shop.common.utils.CommonUtils;
import com.xmlvhy.shop.common.utils.HttpUtils;
import com.xmlvhy.shop.common.utils.WxPayUtils;
import com.xmlvhy.shop.dao.OrderDao;
import com.xmlvhy.shop.dao.OrderItemDao;
import com.xmlvhy.shop.pojo.Order;
import com.xmlvhy.shop.pojo.OrderItem;
import com.xmlvhy.shop.service.OrderService;
import com.xmlvhy.shop.service.CustomerService;
import com.xmlvhy.shop.common.constant.PointsConstant;
import com.xmlvhy.shop.vo.OrderVo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Author: 小莫
 * Date: 2019-03-24 16:28
 * Description:<描述>
 */
@Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderDao orderDao;

    @Autowired
private OrderItemDao orderItemDao;

@Autowired
private CustomerService customerService;

    /**
     *功能描述: 提交订单创建订单以及对应的订单明细
     * @Author 小莫
     * @Date 18:32 2019/03/24
     * @Param [orderVo]
     * @return java.lang.String
     */
    @Override
    public String saveOrder(OrderVo orderVo) {
        // 1. 拆分订单
        List<OrderVo> splitOrders = splitOrder(orderVo);
        
        if (splitOrders.isEmpty()) {
            return null;
        }
        
        // 2. 保存父订单
        OrderVo parentOrder = splitOrders.get(0);
        Order parentOrderEntity = new Order();
        BeanUtils.copyProperties(parentOrder, parentOrderEntity);
        parentOrderEntity.setParentOrderId(0); // 标记为父订单
        int parentRow = orderDao.insertOrder(parentOrderEntity);
        
        if (parentRow < 1) {
            return null;
        }
        
        // 3. 保存子订单
        List<OrderItem> allOrderItems = new ArrayList<>();
        
        for (OrderVo childOrder : splitOrders) {
            Order childOrderEntity = new Order();
            BeanUtils.copyProperties(childOrder, childOrderEntity);
            childOrderEntity.setParentOrderId(parentOrderEntity.getId()); // 关联父订单
            
            // 保存子订单
            int childRow = orderDao.insertOrder(childOrderEntity);
            
            if (childRow >= 1) {
                // 设置订单明细的订单关联
                for (OrderItem item : childOrder.getOrderItemList()) {
                    item.setOrder(childOrderEntity);
                    allOrderItems.add(item);
                }
            }
        }
        
        // 4. 保存所有订单明细
        if (!allOrderItems.isEmpty()) {
            int rows = orderItemDao.insertOrderItemByOrderItems(allOrderItems);
            
            if (rows >= 1) {
                // 订单成功保存后，增加客户积分
                Integer customerId = parentOrderEntity.getCustomer().getId();
                Double totalPrice = parentOrderEntity.getPrice();
                // 假设1元积1分
                Integer points = totalPrice.intValue();
                customerService.addCustomerPoints(customerId, points, PointsConstant.POINTS_CHANGE_TYPE_ORDER, parentOrderEntity.getId(), "订单消费积分");
                return parentOrder.getOrderNumber();
            }
        }
        
        return null;
    }

    /**
     *功能描述: 根据客户id 和订单号查询一条订单
     * @Author 小莫
     * @Date 18:52 2019/03/25
     * @Param [orderNo, id]
     * @return com.xmlvhy.shop.pojo.Order
     */
    @Transactional(propagation = Propagation.SUPPORTS,readOnly = true)
    @Override
    public Order findOrderIdByOrderNoAndCustomerId(String orderNo, Integer id) {
        Order order = orderDao.selectOrderIdByOrderNoAndCustomerId(orderNo, id);
        if (ObjectUtils.isEmpty(order)) {
            return null;
        }
        return order;
    }

    /**
     *功能描述: 根据微信支付服务器响应的内容，拿到订单号查询是否存在
     * @Author 小莫
     * @Date 11:46 2019/04/04
     * @Param [outTradeNo]
     * @return com.xmlvhy.shop.pojo.Order
     */
    @Transactional(propagation = Propagation.SUPPORTS,readOnly = true)
    @Override
    public Order findOrderByOutTradeNo(String outTradeNo) {
        return orderDao.selectOrderByOutTradeNo(outTradeNo);
    }

    @Override
    public List<OrderVo> splitOrder(OrderVo orderVo) {
        List<OrderVo> splitOrders = new ArrayList<>();
        
        // 1. 填充订单商品的仓库和商品类型信息（冗余字段）
        List<OrderItem> orderItems = orderVo.getOrderItemList();
        for (OrderItem item : orderItems) {
            if (item.getProduct() != null) {
                // 设置仓库信息
                item.setWarehouse(item.getProduct().getWarehouse());
                // 设置商品类型信息
                if (item.getProduct().getProductType() != null) {
                    item.setProductTypeId(item.getProduct().getProductType().getId());
                    item.setProductTypeName(item.getProduct().getProductType().getName());
                }
            }
        }
        
        // 2. 按仓库和商品类型分组
        Map<String, List<OrderItem>> groupedItems = orderItems.stream()
            .collect(Collectors.groupingBy(item -> 
                String.format("%s_%s", 
                    Optional.ofNullable(item.getWarehouse()).orElse("DEFAULT"),
                    Optional.ofNullable(item.getProductTypeId()).orElse(0)
                )
            ));
        
        // 3. 为每个分组创建子订单
        Order parentOrder = orderVo;
        parentOrder.setParentOrderId(0); // 标记为父订单
        
        for (Map.Entry<String, List<OrderItem>> entry : groupedItems.entrySet()) {
            String key = entry.getKey();
            List<OrderItem> items = entry.getValue();
            
            // 创建子订单
            OrderVo childOrder = new OrderVo();
            BeanUtils.copyProperties(parentOrder, childOrder);
            childOrder.setOrderNumber(generateOrderNumber()); // 生成新的订单号
            childOrder.setParentOrderId(parentOrder.getId()); // 关联父订单
            childOrder.setOrderItemList(items);
            
            // 计算子订单的总价和商品数量
            Double totalPrice = items.stream()
                .mapToDouble(OrderItem::getPrice)
                .sum();
            Integer totalQuantity = items.stream()
                .mapToInt(OrderItem::getNum)
                .sum();
            
            childOrder.setPrice(totalPrice);
            childOrder.setProductNumber(totalQuantity);
            
            // 设置子订单的配送方式（可以根据仓库或商品类型设置不同的配送方式）
            String[] keyParts = key.split("_");
            String warehouse = keyParts[0];
            String productTypeId = keyParts[1];
            
            if (warehouse.equals("SHANGHAI_WAREHOUSE")) {
                childOrder.setShippingMethod("顺丰速运");
            } else if (warehouse.equals("GUANGZHOU_WAREHOUSE")) {
                childOrder.setShippingMethod("圆通快递");
            } else {
                childOrder.setShippingMethod("普通快递");
            }
            
            splitOrders.add(childOrder);
        }
        
        return splitOrders;
    }
    
    /**
     * 功能描述: 生成唯一订单号
     * @return 订单号
     */
    private String generateOrderNumber() {
        // 使用时间戳 + 随机数生成订单号
        return System.currentTimeMillis() + String.valueOf(new Random().nextInt(1000));
    }

    /**
     *功能描述: 获取某个用户的所有订单以及明细信息
     * @Author 小莫
     * @Date 14:04 2019/03/26
     * @Param [id]
     * @return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public List<OrderVo> getCustomerAllOrders(Integer id) {
        //先获取该用户的所有订单id
        List<Order> orderList = orderDao.selectAllOrderByCustomerId(id);

        List<OrderVo> orderVoList = new ArrayList<>();
        //循环遍历出每个订单对应的明细，每个封装到OrderVo中，最终返回一个orderVo的集合
        for(Order order :orderList){
            //通过订单id 查询出该笔订单的明细
            OrderVo orderVo = new OrderVo();
            List<OrderItem> orderItemList = orderItemDao.selectOrderItemsByOrder(order.getId());
            BeanUtils.copyProperties(order,orderVo);
            orderVo.setOrderItemList(orderItemList);
            orderVoList.add(orderVo);
        }
        return orderVoList;
    }

    /**
     *功能描述: 取消订单操作
     * @Author 小莫
     * @Date 12:01 2019/03/29
     * @Param [id, orderId]
     * @return java.lang.Boolean
     */
    @Override
    public Boolean modifyOrderStatusByCustomerIdAndOrderId(Integer id, Integer orderId) {
        int rows = orderDao.updateOrderStatusByCustomerIdAndOrderId(id, orderId, OrderConstant.ORDER_STATUS_CANCEL_DEAL);
        if (rows >= 1) {
            return true;
        }
        return false;
    }

    /**
     *功能描述: 删除订单操作
     * @Author 小莫
     * @Date 8:53 2019/03/30
     * @Param [id, removeOrderId]
     * @return java.lang.Boolean
     */
    @Override
    public Boolean removeOrderByCustomerIdAndOrderId(Integer id, Integer removeOrderId) {
        int rows = orderDao.updateOrderStatusByCustomerIdAndOrderId(id, removeOrderId, OrderConstant.ORDER_STATUS_DELETE);
        if (rows >= 1) {
            return true;
        }
        return false;
    }

    /**
     *功能描述: 确认收货
     * @Author 小莫
     * @Date 9:40 2019/03/30
     * @Param [id, confirmOrderId]
     * @return java.lang.Boolean
     */
    @Override
    public Boolean confirmOrderByCustomerIdAndOrderId(Integer id, Integer confirmOrderId) {
        int rows = orderDao.updateOrderStatusByCustomerIdAndOrderId(id, confirmOrderId, OrderConstant.ORDER_STATUS_FINISH_DEAL);
        if (rows >= 1) {
            return true;
        }
        return false;
    }

    /**
     *功能描述: 获取不同状态的订单列表
     * @Author 小莫
     * @Date 11:20 2019/03/30
     * @Param [id, status]
     * @return java.util.List<com.xmlvhy.shop.vo.OrderVo>
     */
    @Override
    public List<OrderVo> getDifferenceStatusOrders(Integer id,Integer status) {
        //先获取该用户的所有订单id
        List<Order> orderList = orderDao.selectOrdersByCustomerId(id,status);

        List<OrderVo> orderVoList = new ArrayList<>();
        //循环遍历出每个订单对应的明细，每个封装到OrderVo中，最终返回一个orderVo的集合
        for(Order order :orderList){
            //通过订单id 查询出该笔订单的明细
            OrderVo orderVo = new OrderVo();
            Integer orderId = order.getId();
            List<OrderItem> orderItemList = orderItemDao.selectOrderItemsByOrder(orderId);
            BeanUtils.copyProperties(order,orderVo);
            orderVo.setOrderItemList(orderItemList);
            orderVoList.add(orderVo);
        }
        return orderVoList;
    }

    /**
     *功能描述: 支付成功，修改订单状态
     * @Author 小莫
     * @Date 15:07 2019/04/02
     * @Param [id, out_trade_no]
     * @return java.lang.Boolean
     */
    @Override
    public Boolean modifyOrderStatusByCustomerIdAndOrderNo(Integer id, String out_trade_no) {
        int rows = orderDao.updateOrderStatusByCustomerIdAndOrderNo(id, out_trade_no, OrderConstant.ORDER_STATUS_PAID_NOTSHIPPED);
        if (rows >= 1) {
            return true;
        }
        return false;
    }

    /**
     *功能描述: 支付宝异步通知，修改订单状态，异步通知session失效
     * @Author 小莫
     * @Date 21:45 2019/04/02
     * @Param [out_trade_no]
     * @return java.lang.Boolean
     */
    @Override
    public Boolean modifyOrderStatusByOrderNo(String out_trade_no) {
        int rows = orderDao.updateOrderStatusByOrderNo(out_trade_no, OrderConstant.ORDER_STATUS_PAID_NOTSHIPPED);
        if (rows >= 1) {
            return true;
        }
        return false;
    }

    /**
     *功能描述: 微信支付业务处理，返回微信支付二维码
     * @Author 小莫
     * @Date 15:23 2019/04/03
     * @Param [order, ip]
     * @return java.lang.String
     */
    @Override
    public String getWxPayUrl(Order order,String ip) throws Exception {
        //生成签名
        SortedMap<String,String> params = new TreeMap<>();
        /*必传 微信分配的公众账号ID（企业号corpid即为此appId）*/
        params.put("appid", WxPayConfig.wxpay_appId);
        /*必传 微信支付分配的商户号*/
        params.put("mch_id",WxPayConfig.wxpay_mer_id);
        //随机字符串
        params.put("nonce_str", CommonUtils.generateUUID());
        /*商品描述，必传*/
        params.put("body","小莫水果");
        /*商户订单号*/
        params.put("out_trade_no",order.getOrderNumber());

        /*总金额,单位为分,由元转化为分,*/
        int price = (int) (order.getPrice() * 100);

        params.put("total_fee", String.valueOf(price));

        /*终端IP,必传*/
        params.put("spbill_create_ip",ip);
        /*微信回调地址*/
        params.put("notify_url",WxPayConfig.wxpay_callback);
        /*trade_type=NATIVE，此参数必传。此id为二维码中包含的商品ID，商户自行定义*/
        params.put("trade_type","NATIVE");

        //sign 签名
        String sign = WxPayUtils.createSign(params, WxPayConfig.wxpay_key);
        params.put("sign",sign);

        //map转xml
        String mapToXml = WxPayUtils.mapToXml(params);

        System.out.println("mapToxml= "+ mapToXml);
        //统一下单

        String payResult = HttpUtils.doPost(WxPayConfig.UNIFIED_ORDER_URL, mapToXml, 4000);

        if (null == payResult) {
            return null;
        }

        Map<String, String> payResultMap = WxPayUtils.xmlToMap(payResult);
        System.out.println("payResult= "+ payResultMap.toString());
        if (payResultMap != null) {
            return payResultMap.get("code_url");
        }
        return null;
    }

    public Map<String,String> getWxPayResultMap(Order order,String ip) throws Exception {
        //生成签名
        SortedMap<String,String> params = new TreeMap<>();
        /*必传 微信分配的公众账号ID（企业号corpid即为此appId）*/
        params.put("appid", WxPayConfig.wxpay_appId);
        /*必传 微信支付分配的商户号*/
        params.put("mch_id",WxPayConfig.wxpay_mer_id);
        //随机字符串
        params.put("nonce_str", CommonUtils.generateUUID());
        /*商品描述，必传*/
        params.put("body","小莫水果");
        /*商户订单号*/
        params.put("out_trade_no",order.getOrderNumber());

        /*总金额,单位为分,由元转化为分,*/
        int price = (int) (order.getPrice() * 100);

        params.put("total_fee", String.valueOf(price));

        /*终端IP,必传*/
        params.put("spbill_create_ip",ip);
        /*微信回调地址*/
        params.put("notify_url",WxPayConfig.wxpay_callback);
        /*trade_type=NATIVE，此参数必传。此id为二维码中包含的商品ID，商户自行定义*/
        params.put("trade_type","NATIVE");

        //sign 签名
        String sign = WxPayUtils.createSign(params, WxPayConfig.wxpay_key);
        params.put("sign",sign);

        //map转xml
        String mapToXml = WxPayUtils.mapToXml(params);

        System.out.println("mapToxml= "+ mapToXml);
        //统一下单

        String payResult = HttpUtils.doPost(WxPayConfig.UNIFIED_ORDER_URL, mapToXml, 4000);

        if (null == payResult) {
            return null;
        }

        Map<String, String> payResultMap = WxPayUtils.xmlToMap(payResult);
        if (payResultMap != null) {
            return payResultMap;
        }
        return null;
    }
}
