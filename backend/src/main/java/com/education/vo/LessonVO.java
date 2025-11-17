package com.education.vo;

import lombok.Data;

@Data
public class LessonVO {

    private Long id;

    private Long chapterId;

    private String title;

    private String videoUrl;

    private Integer duration;

    private Integer sortOrder;

    private Boolean isCompleted;  // 是否已完成（学生视角）
}
