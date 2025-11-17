package com.education.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("course")
public class Course implements Serializable {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String title;

    private String description;

    private String coverImage;

    private String category;

    private Long teacherId;

    private Integer enrollmentCount;

    private Integer status;  // 1-已发布，0-草稿，-1-已删除

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
