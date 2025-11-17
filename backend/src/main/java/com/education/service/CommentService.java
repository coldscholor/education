package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.education.entity.Comment;
import com.education.entity.User;
import com.education.exception.BusinessException;
import com.education.mapper.CommentMapper;
import com.education.mapper.UserMapper;
import com.education.vo.CommentVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private UserMapper userMapper;

    /**
     * 发表评论
     */
    @Transactional
    public Long createComment(Long courseId, Long userId, String content, Integer rating, Long parentId) {
        Comment comment = new Comment();
        comment.setCourseId(courseId);
        comment.setUserId(userId);
        comment.setContent(content);
        comment.setRating(rating);
        comment.setParentId(parentId);

        commentMapper.insert(comment);
        return comment.getId();
    }

    /**
     * 获取课程评论列表（分页）
     */
    public Page<CommentVO> getCourseComments(Long courseId, int pageNum, int pageSize) {
        Page<Comment> page = new Page<>(pageNum, pageSize);

        // 只查询顶级评论（非回复）
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getCourseId, courseId)
                .isNull(Comment::getParentId)
                .orderByDesc(Comment::getCreateTime);

        Page<Comment> commentPage = commentMapper.selectPage(page, wrapper);

        // 转换为VO
        Page<CommentVO> voPage = new Page<>(pageNum, pageSize, commentPage.getTotal());
        List<CommentVO> voList = commentPage.getRecords().stream().map(comment -> {
            CommentVO vo = convertToVO(comment);

            // 查询回复
            List<Comment> replies = commentMapper.selectList(
                    new LambdaQueryWrapper<Comment>()
                            .eq(Comment::getParentId, comment.getId())
                            .orderByAsc(Comment::getCreateTime)
            );

            vo.setReplies(replies.stream().map(this::convertToVO).collect(Collectors.toList()));

            return vo;
        }).collect(Collectors.toList());

        voPage.setRecords(voList);
        return voPage;
    }

    /**
     * 删除评论
     */
    @Transactional
    public void deleteComment(Long commentId, Long userId) {
        Comment comment = commentMapper.selectById(commentId);
        if (comment == null) {
            throw new BusinessException("评论不存在");
        }

        // 验证权限
        if (!comment.getUserId().equals(userId)) {
            throw new BusinessException(403, "无权限删除此评论");
        }

        commentMapper.deleteById(commentId);

        // 删除所有回复
        commentMapper.delete(
                new LambdaQueryWrapper<Comment>()
                        .eq(Comment::getParentId, commentId)
        );
    }

    /**
     * 转换为VO
     */
    private CommentVO convertToVO(Comment comment) {
        CommentVO vo = new CommentVO();
        BeanUtils.copyProperties(comment, vo);

        // 查询用户信息
        User user = userMapper.selectById(comment.getUserId());
        if (user != null) {
            vo.setUsername(user.getNickname());
            vo.setUserAvatar(user.getAvatar());
        }

        return vo;
    }
}
