package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class SysMeetingRoom {
    @TableId(type = IdType.AUTO)
    private Long id;

    // 会议室名称
    private String roomName;

    // 容纳人数
    private Integer capacity;

    // 状态 1可用 0停用
    private Integer status;
}