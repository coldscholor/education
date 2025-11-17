package com.education.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AssignmentVO {

    private Long id;

    private Long courseId;

    private String title;

    private String content;

    private LocalDateTime deadline;

    private LocalDateTime createTime;

    private Boolean isSubmitted;  // 是否已提交

    private Boolean isGraded;  // 是否已批改

    private Integer score;  // 得分
}
