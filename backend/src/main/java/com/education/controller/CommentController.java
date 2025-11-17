package com.education.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.education.common.Result;
import com.education.dto.CommentCreateRequest;
import com.education.entity.User;
import com.education.service.CommentService;
import com.education.service.UserService;
import com.education.vo.CommentVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @Autowired
    private UserService userService;

    /**
     * 发表课程评论
     */
    @PostMapping("/courses/{courseId}/comments")
    public Result<Long> createComment(@PathVariable Long courseId,
                                      @Valid @RequestBody CommentCreateRequest request) {
        User currentUser = getCurrentUser();
        Long commentId = commentService.createComment(
                courseId,
                currentUser.getId(),
                request.getContent(),
                request.getRating(),
                request.getParentId()
        );
        return Result.success(commentId);
    }

    /**
     * 获取课程评论列表
     */
    @GetMapping("/courses/{courseId}/comments")
    public Result<Page<CommentVO>> getCourseComments(
            @PathVariable Long courseId,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Page<CommentVO> page = commentService.getCourseComments(courseId, pageNum, pageSize);
        return Result.success(page);
    }

    /**
     * 回复评论
     */
    @PostMapping("/comments/{id}/reply")
    public Result<Long> replyComment(@PathVariable Long id,
                                     @Valid @RequestBody CommentCreateRequest request) {
        User currentUser = getCurrentUser();
        request.setParentId(id);
        
        Long commentId = commentService.createComment(
                null,  // 回复时courseId从父评论获取
                currentUser.getId(),
                request.getContent(),
                null,
                request.getParentId()
        );
        return Result.success(commentId);
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/comments/{id}")
    public Result<Void> deleteComment(@PathVariable Long id) {
        User currentUser = getCurrentUser();
        commentService.deleteComment(id, currentUser.getId());
        return Result.success("删除成功", null);
    }

    /**
     * 获取当前登录用户
     */
    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userService.getUserByUsername(username);
    }
}
