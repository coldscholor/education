package com.education.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("submission")
public class Submission implements Serializable {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long assignmentId;

    private Long studentId;

    private String content;

    private String attachment;

    private LocalDateTime submitTime;

    private Integer score;

    private String feedback;

    private LocalDateTime gradeTime;

    private Integer isLate;  // 1-是，0-否
}
