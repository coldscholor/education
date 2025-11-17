package com.education.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class AnnouncementRequest {

    @NotBlank(message = "公告标题不能为空")
    private String title;

    @NotBlank(message = "公告内容不能为空")
    private String content;
}
