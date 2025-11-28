package com.xmlvhy.shop.service;

import com.xmlvhy.shop.params.CustomerParam;
import com.xmlvhy.shop.pojo.Customer;
import com.xmlvhy.shop.vo.CustomerVo;

import java.util.List;

/**
 * Author: 小莫
 * Date: 2019-03-12 17:26
 * Description: 客户相关业务接口
 */
public interface CustomerService {
    Customer login(String loginName,String password);

    Customer findByPhone(String phone);

    Customer regist(CustomerVo customerVo);

    Boolean modifyCustomerPassword(Customer customer);

    Boolean findByLoginName(String loginName);

    List<Customer> findAllCustomers();

    List<Customer> findCustomersByParams(CustomerParam customerParam);

    Customer findCustomerId(int id);

    Boolean modifyCustomer(CustomerVo customerVo);

    Boolean modifyCustomerStatus(int id);

    Boolean modifyCenterCustomer(Integer customerId, String mobile, String address);
    
    /**
     * 功能描述: 根据客户ID获取积分
     * @param customerId 客户ID
     * @return 积分
     */
    Integer getCustomerPoints(Integer customerId);
    
    /**
     * 功能描述: 增加客户积分
     * @param customerId 客户ID
     * @param points 积分数量
     * @param changeType 积分变动类型
     * @param orderId 关联订单ID
     * @param description 积分变动描述
     * @return 是否成功
     */
    Boolean addCustomerPoints(Integer customerId, Integer points, Integer changeType, Integer orderId, String description);
    
    /**
     * 功能描述: 减少客户积分
     * @param customerId 客户ID
     * @param points 积分数量
     * @param changeType 积分变动类型
     * @param orderId 关联订单ID
     * @param description 积分变动描述
     * @return 是否成功
     */
    Boolean reduceCustomerPoints(Integer customerId, Integer points, Integer changeType, Integer orderId, String description);
    
    /**
     * 功能描述: 处理积分过期
     * @param customerId 客户ID
     * @return 过期积分数量
     */
    Integer expireCustomerPoints(Integer customerId);
}
