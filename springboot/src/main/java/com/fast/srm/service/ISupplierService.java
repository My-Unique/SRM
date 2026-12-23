package com.fast.srm.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fast.srm.domain.Supplier;

import java.util.List;

/**
 * 供应商档案 service接口
 */
public interface ISupplierService {

    /**
     *
     * @param page 分页对象
     * @param supplier
     * @return
     */
    List<Supplier> selectSupplierList(Page<Supplier> page, Supplier supplier);
}