package com.education.controller;

import com.education.common.Result;
import com.education.dto.LessonRequest;
import com.education.entity.User;
import com.education.service.LessonService;
import com.education.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
public class LessonController {

    @Autowired
    private LessonService lessonService;

    @Autowired
    private UserService userService;

    /**
     * 添加课时
     */
    @PostMapping("/chapters/{chapterId}/lessons")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Long> addLesson(@PathVariable Long chapterId,
                                  @Valid @RequestBody LessonRequest request) {
        User currentUser = getCurrentUser();
        Long lessonId = lessonService.addLesson(
                chapterId,
                currentUser.getId(),
                request.getTitle(),
                request.getVideoUrl(),
                request.getDuration(),
                request.getSortOrder()
        );
        return Result.success(lessonId);
    }

    /**
     * 更新课时
     */
    @PutMapping("/lessons/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Void> updateLesson(@PathVariable Long id,
                                     @RequestBody LessonRequest request) {
        User currentUser = getCurrentUser();
        lessonService.updateLesson(
                id,
                currentUser.getId(),
                request.getTitle(),
                request.getVideoUrl(),
                request.getDuration(),
                request.getSortOrder()
        );
        return Result.success("更新成功", null);
    }

    /**
     * 删除课时
     */
    @DeleteMapping("/lessons/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Void> deleteLesson(@PathVariable Long id) {
        User currentUser = getCurrentUser();
        lessonService.deleteLesson(id, currentUser.getId());
        return Result.success("删除成功", null);
    }

    /**
     * 获取课时视频信息（学生）
     */
    @GetMapping("/lessons/{id}/video")
    public Result<java.util.Map<String, String>> getLessonVideo(@PathVariable Long id) {
        com.education.entity.Lesson lesson = lessonService.getLessonById(id);
        
        java.util.Map<String, String> result = new java.util.HashMap<>();
        result.put("videoUrl", lesson.getVideoUrl());
        result.put("title", lesson.getTitle());
        result.put("duration", String.valueOf(lesson.getDuration()));
        
        return Result.success(result);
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
