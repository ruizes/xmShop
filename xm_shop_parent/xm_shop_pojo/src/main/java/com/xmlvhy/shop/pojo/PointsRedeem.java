package com.xmlvhy.shop.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * Author: AI Assistant
 * Date: 2025-05-30
 * Description: 积分兑换实体类，用于记录用户使用积分兑换商品的信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PointsRedeem {
    /*积分兑换记录ID*/
    private Integer id;
    
    /*客户对象*/
    private Customer customer;
    
    /*商品对象*/
    private Product product;
    
    /*兑换所需积分*/
    private Integer requiredPoints;
    
    /*兑换数量*/
    private Integer quantity;
    
    /*兑换状态：0-待审核，1-已审核，2-已发货，3-已完成，4-已取消*/
    private Integer status;
    
    /*兑换时间*/
    private Date redeemTime;
    
    /*审核时间*/
    private Date auditTime;
    
    /*发货时间*/
    private Date shippingTime;
    
    /*完成时间*/
    private Date completeTime;
    
    /*取消时间*/
    private Date cancelTime;
    
    /*收货地址*/
    private String address;
    
    /*物流编号*/
    private String logisticsNumber;
    
    /*备注*/
    private String remark;
}