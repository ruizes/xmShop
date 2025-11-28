package com.xmlvhy.shop.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * Author: AI Assistant
 * Date: 2025-11-28
 * Description: 仓库库存实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseInventory implements Serializable {

    /*库存id*/
    private Integer id;
    /*商品id*/
    private Integer productId;
    /*仓库id*/
    private Integer warehouseId;
    /*库存数量*/
    private Integer quantity;
    /*预警数量*/
    private Integer warningThreshold;
    /*创建时间*/
    private Date createTime;
    /*更新时间*/
    private Date updateTime;

}