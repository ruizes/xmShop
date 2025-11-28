package com.xmlvhy.shop.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * Author: AI Assistant
 * Date: 2025-11-28
 * Description: 仓库实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Warehouse implements Serializable {

    /*仓库id*/
    private Integer id;
    /*仓库名称*/
    private String name;
    /*仓库地址*/
    private String address;
    /*联系人*/
    private String contact;
    /*联系电话*/
    private String phone;
    /*创建时间*/
    private Date createTime;
    /*更新时间*/
    private Date updateTime;

}