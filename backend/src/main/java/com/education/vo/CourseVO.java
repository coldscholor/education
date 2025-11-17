package com.education.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CourseVO {

    private Long id;

    private String title;

    private String description;

    private String coverImage;

    private String category;

    private Long teacherId;

    private String teacherName;

    private Integer enrollmentCount;

    private Integer status;

    private LocalDateTime createTime;
}
