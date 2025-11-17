package com.education.controller;

import com.education.common.Result;
import com.education.entity.User;
import com.education.service.LearningProgressService;
import com.education.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/learning")
public class LearningProgressController {

    @Autowired
    private LearningProgressService progressService;

    @Autowired
    private UserService userService;

    /**
     * 标记课时完成
     */
    @PostMapping("/lessons/{lessonId}/complete")
    @PreAuthorize("hasRole('STUDENT')")
    public Result<Void> completeLesson(@PathVariable Long lessonId) {
        User currentUser = getCurrentUser();
        progressService.completeLesson(currentUser.getId(), lessonId);
        return Result.success("标记成功", null);
    }

    /**
     * 获取课程学习进度
     */
    @GetMapping("/courses/{courseId}/progress")
    @PreAuthorize("hasRole('STUDENT')")
    public Result<Map<String, Object>> getCourseProgress(@PathVariable Long courseId) {
        User currentUser = getCurrentUser();
        Map<String, Object> progress = progressService.getCourseProgress(currentUser.getId(), courseId);
        return Result.success(progress);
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
