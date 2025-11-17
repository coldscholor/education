package com.education.controller;

import com.education.common.Result;
import com.education.dto.AnnouncementRequest;
import com.education.entity.Announcement;
import com.education.entity.User;
import com.education.service.AnnouncementService;
import com.education.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    @Autowired
    private UserService userService;

    /**
     * 发布公告（教师）
     */
    @PostMapping("/courses/{courseId}/announcements")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Long> createAnnouncement(@PathVariable Long courseId,
                                           @Valid @RequestBody AnnouncementRequest request) {
        User currentUser = getCurrentUser();
        Long announcementId = announcementService.createAnnouncement(
                courseId,
                currentUser.getId(),
                request.getTitle(),
                request.getContent()
        );
        return Result.success(announcementId);
    }

    /**
     * 获取课程公告列表
     */
    @GetMapping("/courses/{courseId}/announcements")
    public Result<List<Announcement>> getCourseAnnouncements(@PathVariable Long courseId) {
        List<Announcement> announcements = announcementService.getCourseAnnouncements(courseId);
        return Result.success(announcements);
    }

    /**
     * 更新公告（教师）
     */
    @PutMapping("/announcements/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Void> updateAnnouncement(@PathVariable Long id,
                                           @RequestBody AnnouncementRequest request) {
        User currentUser = getCurrentUser();
        announcementService.updateAnnouncement(
                id,
                currentUser.getId(),
                request.getTitle(),
                request.getContent()
        );
        return Result.success("更新成功", null);
    }

    /**
     * 删除公告（教师）
     */
    @DeleteMapping("/announcements/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Void> deleteAnnouncement(@PathVariable Long id) {
        User currentUser = getCurrentUser();
        announcementService.deleteAnnouncement(id, currentUser.getId());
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
