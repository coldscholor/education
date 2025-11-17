package com.education.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class GradeRequest {

    @NotNull(message = "分数不能为空")
    private Integer score;

    private String feedback;
}
