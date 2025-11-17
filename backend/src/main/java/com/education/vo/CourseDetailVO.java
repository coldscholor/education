package com.education.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class CourseDetailVO {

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

    private List<ChapterVO> chapters;

    private Boolean isEnrolled;  // 当前用户是否已选课

    private Double averageRating;  // 平均评分
}
