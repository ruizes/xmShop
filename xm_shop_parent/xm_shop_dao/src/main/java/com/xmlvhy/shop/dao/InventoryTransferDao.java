package com.xmlvhy.shop.dao;

import com.xmlvhy.shop.pojo.InventoryTransfer;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Author: AI Assistant
 * Date: 2025-11-28
 * Description: 库存调拨数据访问接口
 */
@Repository
public interface InventoryTransferDao {

    /**
     * 功能描述: 添加库存调拨单
     * @param transfer 调拨单信息
     * @return int 受影响行数
     */
    int insertInventoryTransfer(InventoryTransfer transfer);

    /**
     * 功能描述: 根据id删除库存调拨单
     * @param id 调拨单id
     * @return int 受影响行数
     */
    int deleteInventoryTransferById(Integer id);

    /**
     * 功能描述: 更新库存调拨单状态
     * @param id 调拨单id
     * @param status 状态
     * @return int 受影响行数
     */
    int updateTransferStatus(@Param("id") Integer id, @Param("status") Integer status);

    /**
     * 功能描述: 根据id查询库存调拨单
     * @param id 调拨单id
     * @return InventoryTransfer 调拨单信息
     */
    InventoryTransfer selectInventoryTransferById(Integer id);

    /**
     * 功能描述: 查询所有库存调拨单
     * @return List<InventoryTransfer> 调拨单列表
     */
    List<InventoryTransfer> selectAllInventoryTransfers();

    /**
     * 功能描述: 根据状态查询库存调拨单
     * @param status 状态
     * @return List<InventoryTransfer> 调拨单列表
     */
    List<InventoryTransfer> selectTransfersByStatus(Integer status);

}