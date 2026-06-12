package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SysDept {
    // 主键，自增
    @TableId(type = IdType.AUTO)
    private Long id;

    // 部门名称，对应数据库 dept_name 字段
    private String deptName;

    // 父部门ID，对应 parent_id 字段
    private Long parentId;

    // 排序号，对应 sort 字段
    private Integer sort;

    // 状态 1正常 0禁用，对应 status 字段
    private Integer status;

    // 创建时间，对应 create_time 字段
    private LocalDateTime createTime;
}