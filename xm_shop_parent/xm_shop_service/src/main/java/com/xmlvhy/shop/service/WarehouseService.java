package com.xmlvhy.shop.service;

import com.xmlvhy.shop.pojo.Warehouse;
import com.xmlvhy.shop.pojo.WarehouseInventory;
import com.xmlvhy.shop.pojo.InventoryTransfer;
import java.util.List;

/**
 * Author: AI Assistant
 * Date: 2025-11-28
 * Description: 仓库管理服务接口
 */
public interface WarehouseService {

    /**
     * 功能描述: 添加仓库
     * @param warehouse 仓库信息
     * @return Boolean 是否成功
     */
    Boolean addWarehouse(Warehouse warehouse);

    /**
     * 功能描述: 删除仓库
     * @param id 仓库id
     * @return Boolean 是否成功
     */
    Boolean deleteWarehouse(Integer id);

    /**
     * 功能描述: 更新仓库
     * @param warehouse 仓库信息
     * @return Boolean 是否成功
     */
    Boolean updateWarehouse(Warehouse warehouse);

    /**
     * 功能描述: 查询仓库
     * @param id 仓库id
     * @return Warehouse 仓库信息
     */
    Warehouse getWarehouseById(Integer id);

    /**
     * 功能描述: 查询所有仓库
     * @return List<Warehouse> 仓库列表
     */
    List<Warehouse> getAllWarehouses();

    /**
     * 功能描述: 添加商品库存
     * @param inventory 库存信息
     * @return Boolean 是否成功
     */
    Boolean addProductInventory(WarehouseInventory inventory);

    /**
     * 功能描述: 更新商品库存
     * @param inventory 库存信息
     * @return Boolean 是否成功
     */
    Boolean updateProductInventory(WarehouseInventory inventory);

    /**
     * 功能描述: 查询商品库存
     * @param productId 商品id
     * @param warehouseId 仓库id
     * @return WarehouseInventory 库存信息
     */
    WarehouseInventory getInventoryByProductIdAndWarehouseId(Integer productId, Integer warehouseId);

    /**
     * 功能描述: 查询商品所有库存
     * @param productId 商品id
     * @return List<WarehouseInventory> 库存列表
     */
    List<WarehouseInventory> getInventoriesByProductId(Integer productId);

    /**
     * 功能描述: 查询库存预警
     * @return List<WarehouseInventory> 库存预警列表
     */
    List<WarehouseInventory> getLowInventoryWarning();

    /**
     * 功能描述: 创建库存调拨单
     * @param transfer 调拨单信息
     * @return Boolean 是否成功
     */
    Boolean createInventoryTransfer(InventoryTransfer transfer);

    /**
     * 功能描述: 审核库存调拨单
     * @param id 调拨单id
     * @param status 状态
     * @param auditorId 审核人id
     * @return Boolean 是否成功
     */
    Boolean auditInventoryTransfer(Integer id, Integer status, Integer auditorId);

    /**
     * 功能描述: 查询所有调拨单
     * @return List<InventoryTransfer> 调拨单列表
     */
    List<InventoryTransfer> getAllInventoryTransfers();

}