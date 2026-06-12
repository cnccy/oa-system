package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SysUser {
    @TableId(type = IdType.AUTO)
    private Long id;

    // 登录账号
    private String username;

    // 密码（加密存储）
    private String password;

    // 昵称/姓名
    private String nickname;

    // 所属部门ID
    private Long deptId;

    // 手机号
    private String phone;

    // 邮箱
    private String email;

    // 状态 1正常 0禁用
    private Integer status;

    // 创建时间
    private LocalDateTime createTime;
}