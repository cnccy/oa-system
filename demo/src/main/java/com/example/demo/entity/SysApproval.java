package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SysApproval {
    @TableId(type = IdType.AUTO)
    private Long id;

    // 申请人ID
    private Long applyUserId;

    // 类型 1请假 2出差
    private Integer approvalType;

    // 开始时间
    private LocalDateTime startTime;

    // 结束时间
    private LocalDateTime endTime;

    // 申请原因
    private String reason;

    // 审批人ID
    private Long auditUserId;

    // 审批状态 0待审批 1通过 2驳回
    private Integer auditStatus;

    // 创建时间
    private LocalDateTime createTime;
}