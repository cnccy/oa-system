package com.example.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.SysDept;
import com.example.demo.mapper.SysDeptMapper;
import com.example.demo.service.SysDeptService;
import org.springframework.stereotype.Service;

/**
 * 部门业务实现类
 */
@Service
public class SysDeptServiceImpl extends ServiceImpl<SysDeptMapper, SysDept> implements SysDeptService {
    // 父类已实现所有基础方法，此处无需额外代码
}