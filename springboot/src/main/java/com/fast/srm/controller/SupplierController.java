package com.fast.srm.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fast.srm.domain.Supplier;
import com.fast.srm.service.ISupplierService;
import com.fast.system.controller.BaseController;
import com.fast.system.domain.TableDataInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 供应商档案 接口层
 */
@RestController
@RequestMapping("/srm/supplier")
public class SupplierController extends BaseController {
    @Resource
    private ISupplierService supplierService;

    /**
     * 查询供应商列表
     */
    @GetMapping("/selectSupplierList")
    public TableDataInfo selectSupplierList(Supplier supplier) {
        Page<Supplier> page = startPage();
        return getDataTable(supplierService.selectSupplierList(page, supplier));
    }

}