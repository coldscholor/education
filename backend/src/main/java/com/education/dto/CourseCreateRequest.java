package com.education.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class CourseCreateRequest {

    @NotBlank(message = "课程标题不能为空")
    private String title;

    private String description;

    private String coverImage;

    private String category;
}
