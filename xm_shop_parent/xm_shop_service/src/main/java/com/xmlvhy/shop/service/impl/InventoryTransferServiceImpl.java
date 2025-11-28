package com.xmlvhy.shop.service.impl;

import com.xmlvhy.shop.dao.InventoryTransferDao;
import com.xmlvhy.shop.pojo.InventoryTransfer;
import com.xmlvhy.shop.service.InventoryTransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Author: 小莫
 * Date: 2019-03-10 10:39
 * Description: 库存调拨业务逻辑层实现类
 */
@Service
public class InventoryTransferServiceImpl implements InventoryTransferService {

    @Autowired
    private InventoryTransferDao inventoryTransferDao;

    @Override
    @Transactional
    public int addInventoryTransfer(InventoryTransfer inventoryTransfer) {
        return inventoryTransferDao.insertInventoryTransfer(inventoryTransfer);
    }

    @Override
    @Transactional
    public int deleteInventoryTransferById(int id) {
        return inventoryTransferDao.deleteInventoryTransferById(id);
    }

    @Override
    @Transactional
    public int updateTransferStatus(int id, int status) {
        return inventoryTransferDao.updateTransferStatus(id, status);
    }

    @Override
    public InventoryTransfer findInventoryTransferById(int id) {
        return inventoryTransferDao.selectInventoryTransferById(id);
    }

    @Override
    public List<InventoryTransfer> findAllInventoryTransfers() {
        return inventoryTransferDao.selectAllInventoryTransfers();
    }

    @Override
    public List<InventoryTransfer> findTransfersByStatus(int status) {
        return inventoryTransferDao.selectTransfersByStatus(status);
    }
}
