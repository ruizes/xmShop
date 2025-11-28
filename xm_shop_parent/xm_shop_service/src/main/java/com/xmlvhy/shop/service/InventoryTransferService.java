package com.xmlvhy.shop.service;

import com.xmlvhy.shop.pojo.InventoryTransfer;

import java.util.List;

/**
 * Author: 小莫
 * Date: 2019-03-10 10:39
 * Description: 库存调拨业务逻辑层接口
 */
public interface InventoryTransferService {

    int addInventoryTransfer(InventoryTransfer inventoryTransfer);

    int deleteInventoryTransferById(int id);

    int updateTransferStatus(int id, int status);

    InventoryTransfer findInventoryTransferById(int id);

    List<InventoryTransfer> findAllInventoryTransfers();

    List<InventoryTransfer> findTransfersByStatus(int status);
}
