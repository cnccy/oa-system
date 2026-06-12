package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class SysMenu {
    @TableId(type = IdType.AUTO)
    private Long id;

    // 菜单名称
    private String menuName;

    // 父菜单ID
    private Long parentId;

    // 前端路由地址
    private String path;

    // 前端组件路径
    private String component;

    // 权限标识（如 system:user:list）
    private String perms;

    // 类型 1菜单 2按钮
    private Integer type;

    // 排序号
    private Integer sort;

    // 状态 1正常 0禁用
    private Integer status;
}