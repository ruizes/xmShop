package com.xmlvhy.shop.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * Author: AI Assistant
 * Date: 2025-05-30
 * Description: 积分日志实体类，用于记录用户积分的获取和消耗
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PointsLog {
    /*积分日志ID*/
    private Integer id;
    
    /*客户对象*/
    private Customer customer;
    
    /*积分变动数量（正数表示增加，负数表示减少）*/
    private Integer pointsChange;
    
    /*积分变动类型：1-消费获得，2-评价获得，3-兑换商品消耗，4-积分过期*/
    private Integer changeType;
    
    /*相关订单ID（消费或兑换商品时关联）*/
    private Integer orderId;
    
    /*相关评价ID（评价获得积分时关联）*/
    private Integer commentId;
    
    /*积分变动描述*/
    private String description;
    
    /*创建时间*/
    private Date createTime;
    
    /*过期时间（仅积分获得时有效）*/
    private Date expireTime;
    
    /*是否已过期*/
    private Boolean isExpired;
}