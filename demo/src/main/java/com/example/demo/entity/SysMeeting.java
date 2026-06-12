package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SysMeeting {
    @TableId(type = IdType.AUTO)
    private Long id;

    // 会议名称
    private String meetingName;

    // 会议室ID
    private Long roomId;

    // 开始时间
    private LocalDateTime startTime;

    // 结束时间
    private LocalDateTime endTime;

    // 主持人ID
    private Long hostUserId;

    // 会议描述
    private String meetingDesc;

    // 创建时间
    private LocalDateTime createTime;
}
