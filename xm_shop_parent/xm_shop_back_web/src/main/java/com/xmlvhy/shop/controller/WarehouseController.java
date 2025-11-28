package com.xmlvhy.shop.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xmlvhy.shop.common.constant.PaginationConstant;
import com.xmlvhy.shop.pojo.Warehouse;
import com.xmlvhy.shop.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * Author: 小莫
 * Date: 2019-03-10 8:43
 * Description: 仓库管理接口
 */
@Controller
@RequestMapping("/admin/warehouse")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    /**
     *功能描述: 获取所有仓库列表
     * @Author 小莫
     * @Date 22:59 2019/03/10
     * @Param [pageNum, model]
     * @return java.lang.String
     */
    @RequestMapping("findAllWarehouse")
    public String findAllWarehouse(Integer pageNum , Model model) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = PaginationConstant.PAGE_NUM;
        }
        //封装分页插件
        PageHelper.startPage(pageNum,PaginationConstant.PAGE_SIZE);

        List<Warehouse> warehouseList = warehouseService.findAllWarehouses();

        PageInfo<Warehouse> pageInfo = new PageInfo<>(warehouseList);
        model.addAttribute("pageInfo",pageInfo);
        return "warehouseManager";
    }

    /**
     *功能描述: 添加仓库
     * @Author 小莫
     * @Date 23:00 2019/03/10
     * @Param [warehouse, pageNum, model]
     * @return java.lang.String
     */
    @RequestMapping("addWarehouse")
    public String addWarehouse(Warehouse warehouse, Integer pageNum, Model model) {
        try {
            int result = warehouseService.addWarehouse(warehouse);
            if (result > 0) {
                return "redirect:/admin/warehouse/findAllWarehouse?pageNum=" + pageNum;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        model.addAttribute("warehouse", warehouse);
        return "warehouseAdd";
    }

    /**
     *功能描述: 根据id删除仓库
     * @Author 小莫
     * @Date 23:00 2019/03/10
     * @Param [id, pageNum]
     * @return java.lang.String
     */
    @RequestMapping("deleteWarehouseById")
    public String deleteWarehouseById(Integer id, Integer pageNum) {
        try {
            int result = warehouseService.deleteWarehouseById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/warehouse/findAllWarehouse?pageNum=" + pageNum;
    }

    /**
     *功能描述: 根据id获取仓库信息
     * @Author 小莫
     * @Date 23:00 2019/03/10
     * @Param [id, model]
     * @return java.lang.String
     */
    @RequestMapping("findWarehouseById")
    public String findWarehouseById(Integer id, Model model) {
        Warehouse warehouse = warehouseService.findWarehouseById(id);
        model.addAttribute("warehouse", warehouse);
        return "warehouseUpdate";
    }

    /**
     *功能描述: 更新仓库信息
     * @Author 小莫
     * @Date 23:00 2019/03/10
     * @Param [warehouse, pageNum]
     * @return java.lang.String
     */
    @RequestMapping("updateWarehouse")
    public String updateWarehouse(Warehouse warehouse, Integer pageNum) {
        try {
            int result = warehouseService.updateWarehouse(warehouse);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/warehouse/findAllWarehouse?pageNum=" + pageNum;
    }
}
