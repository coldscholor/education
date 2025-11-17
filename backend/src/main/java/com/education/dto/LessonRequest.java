package com.education.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class LessonRequest {

    @NotBlank(message = "课时标题不能为空")
    private String title;

    private String videoUrl;

    private Integer duration;

    private Integer sortOrder;
}
