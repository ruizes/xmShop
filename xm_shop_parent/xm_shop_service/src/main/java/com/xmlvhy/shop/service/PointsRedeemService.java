package com.xmlvhy.shop.service;

import com.xmlvhy.shop.pojo.PointsRedeem;

import java.util.List;

/**
 * Author: AI Assistant
 * Date: 2025-05-30
 * Description: 积分兑换业务类接口
 */
public interface PointsRedeemService {
    
    /**
     * 功能描述: 保存积分兑换记录
     * @param pointsRedeem 积分兑换记录
     * @return 是否成功
     */
    Boolean savePointsRedeem(PointsRedeem pointsRedeem);
    
    /**
     * 功能描述: 根据客户ID获取积分兑换记录列表
     * @param customerId 客户ID
     * @return 积分兑换记录列表
     */
    List<PointsRedeem> getPointsRedeemsByCustomerId(Integer customerId);
    
    /**
     * 功能描述: 根据兑换记录ID获取兑换记录
     * @param redeemId 兑换记录ID
     * @return 积分兑换记录
     */
    PointsRedeem getPointsRedeemById(Integer redeemId);
    
    /**
     * 功能描述: 更新积分兑换记录状态
     * @param redeemId 兑换记录ID
     * @param status 新状态
     * @return 是否成功
     */
    Boolean updatePointsRedeemStatus(Integer redeemId, Integer status);
    
    /**
     * 功能描述: 获取积分兑换记录列表（管理员用）
     * @param status 状态
     * @return 积分兑换记录列表
     */
    List<PointsRedeem> getPointsRedeemsByStatus(Integer status);
}