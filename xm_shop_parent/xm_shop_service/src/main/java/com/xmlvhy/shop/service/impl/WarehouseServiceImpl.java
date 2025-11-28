package com.xmlvhy.shop.service.impl;

import com.xmlvhy.shop.dao.WarehouseDao;
import com.xmlvhy.shop.dao.WarehouseInventoryDao;
import com.xmlvhy.shop.dao.InventoryTransferDao;
import com.xmlvhy.shop.pojo.Warehouse;
import com.xmlvhy.shop.pojo.WarehouseInventory;
import com.xmlvhy.shop.pojo.InventoryTransfer;
import com.xmlvhy.shop.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseDao warehouseDao;

    @Autowired
    private WarehouseInventoryDao warehouseInventoryDao;

    @Autowired
    private InventoryTransferDao inventoryTransferDao;

    // Warehouse CRUD operations
    @Override
    public Boolean addWarehouse(Warehouse warehouse) {
        warehouse.setCreateTime(new Date());
        warehouse.setUpdateTime(new Date());
        return warehouseDao.insertWarehouse(warehouse) > 0;
    }

    @Override
    public Boolean deleteWarehouseById(Integer id) {
        return warehouseDao.deleteWarehouseById(id) > 0;
    }

    @Override
    public Boolean updateWarehouse(Warehouse warehouse) {
        warehouse.setUpdateTime(new Date());
        return warehouseDao.updateWarehouse(warehouse) > 0;
    }

    @Override
    public Warehouse getWarehouseById(Integer id) {
        return warehouseDao.selectWarehouseById(id);
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseDao.selectAllWarehouses();
    }

    // Inventory management operations
    @Override
    public Boolean addProductInventory(WarehouseInventory inventory) {
        inventory.setCreateTime(new Date());
        inventory.setUpdateTime(new Date());
        return warehouseInventoryDao.insertWarehouseInventory(inventory) > 0;
    }

    @Override
    public Boolean updateProductInventory(WarehouseInventory inventory) {
        inventory.setUpdateTime(new Date());
        return warehouseInventoryDao.updateWarehouseInventory(inventory) > 0;
    }

    @Override
    public Boolean deleteProductInventoryById(Integer id) {
        return warehouseInventoryDao.deleteWarehouseInventoryById(id) > 0;
    }

    @Override
    public WarehouseInventory getInventoryByProductIdAndWarehouseId(Integer productId, Integer warehouseId) {
        return warehouseInventoryDao.selectInventoryByProductIdAndWarehouseId(productId, warehouseId);
    }

    @Override
    public List<WarehouseInventory> getInventoriesByProductId(Integer productId) {
        return warehouseInventoryDao.selectInventoriesByProductId(productId);
    }

    @Override
    public List<WarehouseInventory> getLowInventoryWarning() {
        return warehouseInventoryDao.selectLowInventory();
    }

    // Inventory transfer operations
    @Override
    public Boolean createInventoryTransfer(InventoryTransfer transfer) {
        transfer.setCreateTime(new Date());
        transfer.setUpdateTime(new Date());
        return inventoryTransferDao.insertInventoryTransfer(transfer) > 0;
    }

    @Override
    public Boolean auditInventoryTransfer(Integer id, Integer status, Integer auditorId) {
        InventoryTransfer transfer = inventoryTransferDao.selectInventoryTransferById(id);
        if (transfer == null) {
            return false;
        }
        transfer.setStatus(status);
        transfer.setAuditorId(auditorId);
        transfer.setAuditTime(new Date());
        transfer.setUpdateTime(new Date());
        
        // If audit is approved, update inventory for both warehouses
        if (status == 1) {
            // Decrease quantity from source warehouse
            WarehouseInventory sourceInventory = warehouseInventoryDao.selectInventoryByProductIdAndWarehouseId(
                    transfer.getProductId(), transfer.getOutWarehouseId());
            sourceInventory.setQuantity(sourceInventory.getQuantity() - transfer.getQuantity());
            warehouseInventoryDao.updateWarehouseInventory(sourceInventory);
            
            // Increase quantity to target warehouse
            WarehouseInventory targetInventory = warehouseInventoryDao.selectInventoryByProductIdAndWarehouseId(
                    transfer.getProductId(), transfer.getInWarehouseId());
            targetInventory.setQuantity(targetInventory.getQuantity() + transfer.getQuantity());
            warehouseInventoryDao.updateWarehouseInventory(targetInventory);
        }
        
        return inventoryTransferDao.updateInventoryTransfer(transfer) > 0;
    }

    @Override
    public InventoryTransfer getInventoryTransferById(Integer id) {
        return inventoryTransferDao.selectInventoryTransferById(id);
    }

    @Override
    public List<InventoryTransfer> getAllInventoryTransfers() {
        return inventoryTransferDao.selectAllInventoryTransfers();
    }

    @Override
    public List<InventoryTransfer> getInventoryTransfersByStatus(Integer status) {
        return inventoryTransferDao.selectTransfersByStatus(status);
    }
}
