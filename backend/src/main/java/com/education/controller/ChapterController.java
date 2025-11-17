package com.education.controller;

import com.education.common.Result;
import com.education.dto.ChapterRequest;
import com.education.entity.User;
import com.education.service.ChapterService;
import com.education.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
public class ChapterController {

    @Autowired
    private ChapterService chapterService;

    @Autowired
    private UserService userService;

    /**
     * 添加章节
     */
    @PostMapping("/courses/{courseId}/chapters")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Long> addChapter(@PathVariable Long courseId,
                                   @Valid @RequestBody ChapterRequest request) {
        User currentUser = getCurrentUser();
        Long chapterId = chapterService.addChapter(
                courseId,
                currentUser.getId(),
                request.getTitle(),
                request.getSortOrder()
        );
        return Result.success(chapterId);
    }

    /**
     * 更新章节
     */
    @PutMapping("/chapters/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Void> updateChapter(@PathVariable Long id,
                                      @RequestBody ChapterRequest request) {
        User currentUser = getCurrentUser();
        chapterService.updateChapter(
                id,
                currentUser.getId(),
                request.getTitle(),
                request.getSortOrder()
        );
        return Result.success("更新成功", null);
    }

    /**
     * 删除章节
     */
    @DeleteMapping("/chapters/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Void> deleteChapter(@PathVariable Long id) {
        User currentUser = getCurrentUser();
        chapterService.deleteChapter(id, currentUser.getId());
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
