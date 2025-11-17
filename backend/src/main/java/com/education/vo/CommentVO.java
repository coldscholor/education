package com.education.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class CommentVO {

    private Long id;

    private Long courseId;

    private Long userId;

    private String username;

    private String userAvatar;

    private String content;

    private Integer rating;

    private Long parentId;

    private LocalDateTime createTime;

    private List<CommentVO> replies;  // 回复列表
}
