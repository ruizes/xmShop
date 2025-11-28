package com.xmlvhy.shop.service;

import com.xmlvhy.shop.pojo.PointsLog;
import com.xmlvhy.shop.pojo.Customer;

import java.util.Date;
import java.util.List;

/**
 * Author: AI Assistant
 * Date: 2025-05-30
 * Description: 积分日志业务类接口
 */
public interface PointsLogService {
    
    /**
     * 功能描述: 保存积分日志
     * @param pointsLog 积分日志
     * @return 是否成功
     */
    Boolean savePointsLog(PointsLog pointsLog);
    
    /**
     * 功能描述: 根据客户ID获取积分日志列表
     * @param customerId 客户ID
     * @return 积分日志列表
     */
    List<PointsLog> getPointsLogsByCustomerId(Integer customerId);
    
    /**
     * 功能描述: 根据客户ID和时间范围获取积分日志列表
     * @param customerId 客户ID
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return 积分日志列表
     */
    List<PointsLog> getPointsLogsByCustomerIdAndDateRange(Integer customerId, Date startDate, Date endDate);
    
    /**
     * 功能描述: 获取即将过期的积分
     * @param customerId 客户ID
     * @param daysBeforeExpire 提前天数
     * @return 即将过期的积分数量
     */
    Integer getExpiringPoints(Integer customerId, Integer daysBeforeExpire);
    
    /**
     * 功能描述: 处理积分过期
     * @param customerId 客户ID
     * @return 过期积分数量
     */
    Integer expirePoints(Integer customerId);
}