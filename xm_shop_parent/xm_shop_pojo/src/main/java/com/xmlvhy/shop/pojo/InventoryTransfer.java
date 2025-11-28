package com.xmlvhy.shop.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * Author: AI Assistant
 * Date: 2025-11-28
 * Description: 库存调拨实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryTransfer implements Serializable {

    /*调拨单id*/
    private Integer id;
    /*商品id*/
    private Integer productId;
    /*调出仓库id*/
    private Integer fromWarehouseId;
    /*调入仓库id*/
    private Integer toWarehouseId;
    /*调拨数量*/
    private Integer quantity;
    /*调拨状态 0-申请中 1-已完成 2-已取消*/
    private Integer status;
    /*申请人id*/
    private Integer applicantId;
    /*审核人id*/
    private Integer auditorId;
    /*申请时间*/
    private Date applyTime;
    /*审核时间*/
    private Date auditTime;
    /*备注*/
    private String remark;

}