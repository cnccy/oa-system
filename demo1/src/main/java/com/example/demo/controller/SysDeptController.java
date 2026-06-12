package com.example.demo.controller;

import com.example.demo.entity.SysDept;
import com.example.demo.service.SysDeptService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 部门接口控制器
 */
@RestController
@RequestMapping("/dept")
public class SysDeptController {

    // 注入业务对象
    @Resource
    private SysDeptService deptService;

    /**
     * 查询所有部门
     * 访问地址：GET http://localhost:8080/dept/list
     */
    @GetMapping("/list")
    public List<SysDept> listAll() {
        return deptService.list();
    }

    /**
     * 根据ID查询单个部门
     * 访问地址：GET http://localhost:8080/dept/1
     */
    @GetMapping("/{id}")
    public SysDept getById(@PathVariable Long id) {
        return deptService.getById(id);
    }

    /**
     * 新增部门
     * 访问地址：POST http://localhost:8080/dept
     */
    @PostMapping
    public boolean addDept(@RequestBody SysDept dept) {
        return deptService.save(dept);
    }

    /**
     * 修改部门
     * 访问地址：PUT http://localhost:8080/dept
     */
    @PutMapping
    public boolean updateDept(@RequestBody SysDept dept) {
        return deptService.updateById(dept);
    }

    /**
     * 删除部门
     * 访问地址：DELETE http://localhost:8080/dept/1
     */
    @DeleteMapping("/{id}")
    public boolean deleteDept(@PathVariable Long id) {
        return deptService.removeById(id);
    }
}