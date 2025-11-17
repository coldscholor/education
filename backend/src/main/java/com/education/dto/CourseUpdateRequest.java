package com.education.dto;

import lombok.Data;

@Data
public class CourseUpdateRequest {

    private String title;

    private String description;

    private String coverImage;

    private String category;

    private Integer status;  // 1-已发布，0-草稿
}
