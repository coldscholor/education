package com.education.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Data
public class AssignmentCreateRequest {

    @NotBlank(message = "作业标题不能为空")
    private String title;

    private String content;

    private LocalDateTime deadline;
}
