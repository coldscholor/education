package com.education.vo;

import lombok.Data;

import java.util.List;

@Data
public class ChapterVO {

    private Long id;

    private Long courseId;

    private String title;

    private Integer sortOrder;

    private List<LessonVO> lessons;
}
