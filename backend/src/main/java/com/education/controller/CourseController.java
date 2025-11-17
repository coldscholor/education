package com.education.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.education.common.Result;
import com.education.dto.CourseCreateRequest;
import com.education.dto.CourseUpdateRequest;
import com.education.entity.User;
import com.education.service.CourseService;
import com.education.service.UserService;
import com.education.vo.CourseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private UserService userService;

    /**
     * 创建课程（教师）
     */
    @PostMapping
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Long> createCourse(@Valid @RequestBody CourseCreateRequest request) {
        User currentUser = getCurrentUser();
        Long courseId = courseService.createCourse(
                currentUser.getId(),
                request.getTitle(),
                request.getDescription(),
                request.getCoverImage(),
                request.getCategory()
        );
        return Result.success(courseId);
    }

    /**
     * 更新课程（教师）
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Void> updateCourse(@PathVariable Long id,
                                     @RequestBody CourseUpdateRequest request) {
        User currentUser = getCurrentUser();
        courseService.updateCourse(
                id,
                currentUser.getId(),
                request.getTitle(),
                request.getDescription(),
                request.getCoverImage(),
                request.getCategory(),
                request.getStatus()
        );
        return Result.success("更新成功", null);
    }

    /**
     * 删除课程（教师）
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Void> deleteCourse(@PathVariable Long id) {
        User currentUser = getCurrentUser();
        courseService.deleteCourse(id, currentUser.getId());
        return Result.success("删除成功", null);
    }

    /**
     * 查询课程列表（分页、搜索、筛选）
     */
    @GetMapping
    public Result<Page<CourseVO>> getCourseList(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category) {
        Page<CourseVO> page = courseService.getCourseList(pageNum, pageSize, keyword, category);
        return Result.success(page);
    }

    /**
     * 获取课程详情
     */
    @GetMapping("/{id}")
    public Result<com.education.vo.CourseDetailVO> getCourseDetail(@PathVariable Long id) {
        Long studentId = null;
        try {
            User currentUser = getCurrentUser();
            studentId = currentUser.getId();
        } catch (Exception e) {
            // 未登录用户也可以查看课程详情
        }

        com.education.vo.CourseDetailVO detail = courseService.getCourseDetail(id, studentId);
        return Result.success(detail);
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
