package com.xmlvhy.shop.dao;

import com.xmlvhy.shop.pojo.PointsRedeem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Author: AI Assistant
 * Date: 2025-05-30
 * Description: 积分兑换数据访问接口
 */
public interface PointsRedeemDao {
    
    /**
     * 功能描述: 插入积分兑换记录
     * @param pointsRedeem 积分兑换记录
     * @return 影响行数
     */
    int insertPointsRedeem(PointsRedeem pointsRedeem);
    
    /**
     * 功能描述: 根据客户ID查询积分兑换记录
     * @param customerId 客户ID
     * @return 积分兑换记录列表
     */
    List<PointsRedeem> selectPointsRedeemsByCustomerId(@Param("customerId") Integer customerId);
    
    /**
     * 功能描述: 根据兑换记录ID查询兑换记录
     * @param redeemId 兑换记录ID
     * @return 积分兑换记录
     */
    PointsRedeem selectPointsRedeemById(@Param("redeemId") Integer redeemId);
    
    /**
     * 功能描述: 更新积分兑换记录状态
     * @param redeemId 兑换记录ID
     * @param status 新状态
     * @return 影响行数
     */
    int updatePointsRedeemStatus(
        @Param("redeemId") Integer redeemId,
        @Param("status") Integer status
    );
    
    /**
     * 功能描述: 根据状态查询积分兑换记录列表
     * @param status 状态
     * @return 积分兑换记录列表
     */
    List<PointsRedeem> selectPointsRedeemsByStatus(@Param("status") Integer status);
}