package com.education.controller;

import com.education.common.Result;
import com.education.entity.User;
import com.education.service.EnrollmentService;
import com.education.service.UserService;
import com.education.vo.CourseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private UserService userService;

    /**
     * 选修课程
     */
    @PostMapping("/{courseId}")
    @PreAuthorize("hasRole('STUDENT')")
    public Result<Void> enrollCourse(@PathVariable Long courseId) {
        User currentUser = getCurrentUser();
        enrollmentService.enrollCourse(currentUser.getId(), courseId);
        return Result.success("选课成功", null);
    }

    /**
     * 退选课程
     */
    @DeleteMapping("/{courseId}")
    @PreAuthorize("hasRole('STUDENT')")
    public Result<Void> unenrollCourse(@PathVariable Long courseId) {
        User currentUser = getCurrentUser();
        enrollmentService.unenrollCourse(currentUser.getId(), courseId);
        return Result.success("退课成功", null);
    }

    /**
     * 获取我的课程列表
     */
    @GetMapping("/my-courses")
    @PreAuthorize("hasRole('STUDENT')")
    public Result<List<CourseVO>> getMyCourses() {
        User currentUser = getCurrentUser();
        List<CourseVO> courses = enrollmentService.getMyCourses(currentUser.getId());
        return Result.success(courses);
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
