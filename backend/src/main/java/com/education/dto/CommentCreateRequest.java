package com.education.dto;

import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

@Data
public class CommentCreateRequest {

    @NotBlank(message = "评论内容不能为空")
    private String content;

    @Min(value = 1, message = "评分最小为1")
    @Max(value = 5, message = "评分最大为5")
    private Integer rating;

    private Long parentId;  // 父评论ID（回复时使用）
}
