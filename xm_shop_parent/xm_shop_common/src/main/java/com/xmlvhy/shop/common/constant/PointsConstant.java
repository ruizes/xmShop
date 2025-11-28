package com.xmlvhy.shop.common.constant;

/**
 * Author: AI Assistant
 * Date: 2025-05-30
 * Description: 积分常量类
 */
public class PointsConstant {
    
    /**
     * 积分变动类型：订单消费
     */
    public static final Integer POINTS_CHANGE_TYPE_ORDER = 1;
    
    /**
     * 积分变动类型：兑换商品
     */
    public static final Integer POINTS_CHANGE_TYPE_REDEEM = 2;
    
    /**
     * 积分变动类型：签到
     */
    public static final Integer POINTS_CHANGE_TYPE_SIGN_IN = 3;
    
    /**
     * 积分变动类型：系统赠送
     */
    public static final Integer POINTS_CHANGE_TYPE_SYSTEM_GIFT = 4;
    
    /**
     * 积分变动类型：过期失效
     */
    public static final Integer POINTS_CHANGE_TYPE_EXPIRE = 5;
}