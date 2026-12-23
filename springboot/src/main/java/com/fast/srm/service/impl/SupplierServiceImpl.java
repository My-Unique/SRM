package com.fast.srm.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fast.srm.domain.Supplier;
import com.fast.srm.mapper.SupplierMapper;
import com.fast.srm.service.ISupplierService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 供应商档案 业务实现
 */
@Service
public class SupplierServiceImpl implements ISupplierService {
    @Resource
    private SupplierMapper supplierMapper;

    /**
     * 查询供应商列表
     * @param page 分页对象
     * @param supplier 查询参数
     * @return 分页结果
     */
    @Override
    public List<Supplier> selectSupplierList(Page<Supplier> page, Supplier supplier) {
        return supplierMapper.selectSupplierList(page, supplier);
    }
}