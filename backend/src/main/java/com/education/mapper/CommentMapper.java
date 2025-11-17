package com.education.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface CommentMapper extends BaseMapper<Comment> {

    @Select("SELECT AVG(rating) FROM comment WHERE course_id = #{courseId} AND rating IS NOT NULL")
    Double getAverageRating(Long courseId);
}
