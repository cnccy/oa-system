package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.entity.SysDept;

/**
 * 部门业务接口
 */
public interface SysDeptService extends IService<SysDept> {
    // 继承 IService 自带基础CRUD方法，这里不用写额外代码
}