package com.education.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("question")
public class Question implements Serializable {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long examId;

    private String type;  // SINGLE, MULTIPLE, JUDGE

    private String content;

    private String options;  // JSON字符串

    private String answer;

    private Integer score;

    private Integer sortOrder;
}
