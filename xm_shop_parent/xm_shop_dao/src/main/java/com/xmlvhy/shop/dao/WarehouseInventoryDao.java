package com.xmlvhy.shop.dao;

import com.xmlvhy.shop.pojo.WarehouseInventory;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Author: AI Assistant
 * Date: 2025-11-28
 * Description: 仓库库存数据访问接口
 */
@Repository
public interface WarehouseInventoryDao {

    /**
     * 功能描述: 添加仓库库存
     * @param inventory 库存信息
     * @return int 受影响行数
     */
    int insertWarehouseInventory(WarehouseInventory inventory);

    /**
     * 功能描述: 根据id删除仓库库存
     * @param id 库存id
     * @return int 受影响行数
     */
    int deleteWarehouseInventoryById(Integer id);

    /**
     * 功能描述: 更新仓库库存
     * @param inventory 库存信息
     * @return int 受影响行数
     */
    int updateWarehouseInventory(WarehouseInventory inventory);

    /**
     * 功能描述: 根据商品id和仓库id查询库存
     * @param productId 商品id
     * @param warehouseId 仓库id
     * @return WarehouseInventory 库存信息
     */
    WarehouseInventory selectInventoryByProductIdAndWarehouseId(@Param("productId") Integer productId, @Param("warehouseId") Integer warehouseId);

    /**
     * 功能描述: 根据商品id查询所有仓库的库存
     * @param productId 商品id
     * @return List<WarehouseInventory> 库存列表
     */
    List<WarehouseInventory> selectInventoriesByProductId(Integer productId);

    /**
     * 功能描述: 查询所有低于预警阈值的库存
     * @return List<WarehouseInventory> 库存预警列表
     */
    List<WarehouseInventory> selectLowInventory();

}