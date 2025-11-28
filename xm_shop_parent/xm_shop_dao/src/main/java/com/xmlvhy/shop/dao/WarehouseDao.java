package com.xmlvhy.shop.dao;

import com.xmlvhy.shop.pojo.Warehouse;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Author: AI Assistant
 * Date: 2025-11-28
 * Description: 仓库数据访问接口
 */
@Repository
public interface WarehouseDao {

    /**
     * 功能描述: 添加仓库
     * @param warehouse 仓库信息
     * @return int 受影响行数
     */
    int insertWarehouse(Warehouse warehouse);

    /**
     * 功能描述: 根据id删除仓库
     * @param id 仓库id
     * @return int 受影响行数
     */
    int deleteWarehouseById(Integer id);

    /**
     * 功能描述: 更新仓库信息
     * @param warehouse 仓库信息
     * @return int 受影响行数
     */
    int updateWarehouse(Warehouse warehouse);

    /**
     * 功能描述: 根据id查询仓库
     * @param id 仓库id
     * @return Warehouse 仓库信息
     */
    Warehouse selectWarehouseById(Integer id);

    /**
     * 功能描述: 查询所有仓库
     * @return List<Warehouse> 仓库列表
     */
    List<Warehouse> selectAllWarehouses();

}