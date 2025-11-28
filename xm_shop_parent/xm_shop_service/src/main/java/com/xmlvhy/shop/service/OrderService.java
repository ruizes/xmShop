package com.xmlvhy.shop.service;

import com.xmlvhy.shop.pojo.Order;
import com.xmlvhy.shop.vo.OrderVo;

import java.util.List;
import java.util.Map;

/**
 * Author: 小莫
 * Date: 2019-03-24 15:57
 * Description: 订单业务类接口
 */
public interface OrderService {

    String saveOrder(OrderVo orderVo);

    Order findOrderIdByOrderNoAndCustomerId(String orderNo,Integer id);

    Order findOrderByOutTradeNo(String orderNo);

    List<OrderVo> getCustomerAllOrders(Integer id);

    Boolean modifyOrderStatusByCustomerIdAndOrderId(Integer id, Integer orderId);

    Boolean removeOrderByCustomerIdAndOrderId(Integer id, Integer removeOrderId);

    Boolean confirmOrderByCustomerIdAndOrderId(Integer id, Integer confirmOrderId);

    List<OrderVo> getDifferenceStatusOrders(Integer id,Integer status);

    Boolean modifyOrderStatusByCustomerIdAndOrderNo(Integer id, String out_trade_no);

    Boolean modifyOrderStatusByOrderNo(String out_trade_no);

    String getWxPayUrl(Order order,String ip) throws Exception;

    Map<String,String> getWxPayResultMap(Order order, String ip) throws Exception;
    
    /**
     * 功能描述: 拆分订单，按仓库和商品类型进行拆分
     * @param orderVo 原始订单
     * @return 拆分后的订单列表
     */
    List<OrderVo> splitOrder(OrderVo orderVo);
}
