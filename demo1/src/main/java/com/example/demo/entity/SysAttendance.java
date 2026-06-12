package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class SysAttendance {
    @TableId(type = IdType.AUTO)
    private Long id;

    // 用户ID
    private Long userId;

    // 签到时间
    private LocalDateTime clockInTime;

    // 签退时间
    private LocalDateTime clockOutTime;

    // 考勤日期
    private LocalDate attendanceDate;

    // 状态 1正常 2迟到 3早退 4缺勤
    private Integer status;
}