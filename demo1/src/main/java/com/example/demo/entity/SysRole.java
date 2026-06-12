package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SysRole {
    @TableId(type = IdType.AUTO)
    private Long id;

    // 角色名称
    private String roleName;

    // 角色标识（如 admin、employee）
    private String roleCode;

    // 角色备注
    private String remark;

    // 创建时间
    private LocalDateTime createTime;
}