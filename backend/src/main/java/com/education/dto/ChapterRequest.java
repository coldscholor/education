package com.education.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class ChapterRequest {

    @NotBlank(message = "章节标题不能为空")
    private String title;

    private Integer sortOrder;
}
