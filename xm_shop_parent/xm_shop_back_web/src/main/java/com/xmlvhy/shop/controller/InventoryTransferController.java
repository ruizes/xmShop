package com.xmlvhy.shop.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xmlvhy.shop.common.constant.PaginationConstant;
import com.xmlvhy.shop.pojo.InventoryTransfer;
import com.xmlvhy.shop.pojo.Warehouse;
import com.xmlvhy.shop.service.InventoryTransferService;
import com.xmlvhy.shop.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * Author: 小莫
 * Date: 2019-03-10 8:43
 * Description: 库存调拨管理接口
 */
@Controller
@RequestMapping("/admin/inventoryTransfer")
public class InventoryTransferController {

    @Autowired
    private InventoryTransferService inventoryTransferService;

    @Autowired
    private WarehouseService warehouseService;

    /**
     * 功能描述: 页面数据初始化，所有方法执行前执行，将所有仓库信息先拿到
     *
     * @return java.util.List<com.xmlvhy.shop.pojo.Warehouse>
     * @Author 小莫
     * @Date 8:56 2019/03/10
     * @Param []
     */
    @ModelAttribute("warehouses")
    public List<Warehouse> loadWarehouses() {
        List<Warehouse> warehouses = warehouseService.findAllWarehouses();
        return warehouses;
    }

    /**
     *功能描述: 获取所有库存调拨单列表
     * @Author 小莫
     * @Date 22:59 2019/03/10
     * @Param [pageNum, model]
     * @return java.lang.String
     */
    @RequestMapping("findAllInventoryTransfers")
    public String findAllInventoryTransfers(Integer pageNum , Model model) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = PaginationConstant.PAGE_NUM;
        }
        //封装分页插件
        PageHelper.startPage(pageNum,PaginationConstant.PAGE_SIZE);

        List<InventoryTransfer> transferList = inventoryTransferService.findAllInventoryTransfers();

        PageInfo<InventoryTransfer> pageInfo = new PageInfo<>(transferList);
        model.addAttribute("pageInfo",pageInfo);
        return "inventoryTransferManager";
    }

    /**
     *功能描述: 添加库存调拨单
     * @Author 小莫
     * @Date 23:00 2019/03/10
     * @Param [inventoryTransfer, pageNum, model]
     * @return java.lang.String
     */
    @RequestMapping("addInventoryTransfer")
    public String addInventoryTransfer(InventoryTransfer inventoryTransfer, Integer pageNum, Model model) {
        try {
            int result = inventoryTransferService.addInventoryTransfer(inventoryTransfer);
            if (result > 0) {
                return "redirect:/admin/inventoryTransfer/findAllInventoryTransfers?pageNum=" + pageNum;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        model.addAttribute("inventoryTransfer", inventoryTransfer);
        return "inventoryTransferAdd";
    }

    /**
     *功能描述: 根据id删除库存调拨单
     * @Author 小莫
     * @Date 23:00 2019/03/10
     * @Param [id, pageNum]
     * @return java.lang.String
     */
    @RequestMapping("deleteInventoryTransferById")
    public String deleteInventoryTransferById(Integer id, Integer pageNum) {
        try {
            int result = inventoryTransferService.deleteInventoryTransferById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/inventoryTransfer/findAllInventoryTransfers?pageNum=" + pageNum;
    }

    /**
     *功能描述: 根据id获取库存调拨单信息
     * @Author 小莫
     * @Date 23:00 2019/03/10
     * @Param [id, model]
     * @return java.lang.String
     */
    @RequestMapping("findInventoryTransferById")
    public String findInventoryTransferById(Integer id, Model model) {
        InventoryTransfer transfer = inventoryTransferService.findInventoryTransferById(id);
        model.addAttribute("inventoryTransfer", transfer);
        return "inventoryTransferUpdate";
    }

    /**
     *功能描述: 更新库存调拨单状态
     * @Author 小莫
     * @Date 23:00 2019/03/10
     * @Param [id, status, pageNum]
     * @return java.lang.String
     */
    @RequestMapping("updateTransferStatus")
    public String updateTransferStatus(Integer id, Integer status, Integer pageNum) {
        try {
            int result = inventoryTransferService.updateTransferStatus(id, status);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/inventoryTransfer/findAllInventoryTransfers?pageNum=" + pageNum;
    }
}
