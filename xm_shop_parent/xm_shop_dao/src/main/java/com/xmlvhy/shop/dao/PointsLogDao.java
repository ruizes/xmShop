package com.xmlvhy.shop.dao;

import com.xmlvhy.shop.pojo.PointsLog;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * Author: AI Assistant
 * Date: 2025-05-30
 * Description: 积分日志数据访问接口
 */
public interface PointsLogDao {
    
    /**
     * 功能描述: 插入积分日志
     * @param pointsLog 积分日志
     * @return 影响行数
     */
    int insertPointsLog(PointsLog pointsLog);
    
    /**
     * 功能描述: 根据客户ID查询积分日志
     * @param customerId 客户ID
     * @return 积分日志列表
     */
    List<PointsLog> selectPointsLogsByCustomerId(@Param("customerId") Integer customerId);
    
    /**
     * 功能描述: 根据客户ID和时间范围查询积分日志
     * @param customerId 客户ID
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return 积分日志列表
     */
    List<PointsLog> selectPointsLogsByCustomerIdAndDateRange(
        @Param("customerId") Integer customerId,
        @Param("startDate") Date startDate,
        @Param("endDate") Date endDate
    );
    
    /**
     * 功能描述: 查询即将过期的积分
     * @param customerId 客户ID
     * @param currentDate 当前时间
     * @return 即将过期的积分数量
     */
    Integer selectExpiringPoints(
        @Param("customerId") Integer customerId,
        @Param("currentDate") Date currentDate
    );
    
    /**
     * 功能描述: 处理积分过期
     * @param customerId 客户ID
     * @param currentDate 当前时间
     * @return 过期积分数量
     */
    Integer expirePoints(
        @Param("customerId") Integer customerId,
        @Param("currentDate") Date currentDate
    );
}