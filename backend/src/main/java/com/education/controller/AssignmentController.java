package com.education.controller;

import com.education.common.Result;
import com.education.dto.AssignmentCreateRequest;
import com.education.dto.GradeRequest;
import com.education.dto.SubmissionRequest;
import com.education.entity.Assignment;
import com.education.entity.Submission;
import com.education.entity.User;
import com.education.service.AssignmentService;
import com.education.service.SubmissionService;
import com.education.service.UserService;
import com.education.vo.AssignmentVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    @Autowired
    private SubmissionService submissionService;

    @Autowired
    private UserService userService;

    /**
     * 发布作业（教师）
     */
    @PostMapping("/courses/{courseId}/assignments")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Long> createAssignment(@PathVariable Long courseId,
                                         @Valid @RequestBody AssignmentCreateRequest request) {
        User currentUser = getCurrentUser();
        Long assignmentId = assignmentService.createAssignment(
                courseId,
                currentUser.getId(),
                request.getTitle(),
                request.getContent(),
                request.getDeadline()
        );
        return Result.success(assignmentId);
    }

    /**
     * 获取课程作业列表
     */
    @GetMapping("/courses/{courseId}/assignments")
    public Result<List<AssignmentVO>> getAssignments(@PathVariable Long courseId) {
        Long studentId = null;
        try {
            User currentUser = getCurrentUser();
            if ("STUDENT".equals(currentUser.getRole())) {
                studentId = currentUser.getId();
            }
        } catch (Exception e) {
            // 未登录或非学生
        }

        List<AssignmentVO> assignments = assignmentService.getAssignmentsByCourse(courseId, studentId);
        return Result.success(assignments);
    }

    /**
     * 获取作业详情
     */
    @GetMapping("/assignments/{id}")
    public Result<Assignment> getAssignment(@PathVariable Long id) {
        Assignment assignment = assignmentService.getAssignmentById(id);
        return Result.success(assignment);
    }

    /**
     * 提交作业（学生）
     */
    @PostMapping("/assignments/{id}/submit")
    @PreAuthorize("hasRole('STUDENT')")
    public Result<Void> submitAssignment(@PathVariable Long id,
                                         @Valid @RequestBody SubmissionRequest request) {
        User currentUser = getCurrentUser();
        submissionService.submitAssignment(
                id,
                currentUser.getId(),
                request.getContent(),
                request.getAttachment()
        );
        return Result.success("提交成功", null);
    }

    /**
     * 获取作业提交列表（教师）
     */
    @GetMapping("/assignments/{id}/submissions")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<List<Submission>> getSubmissions(@PathVariable Long id) {
        User currentUser = getCurrentUser();
        List<Submission> submissions = submissionService.getSubmissionsByAssignment(id, currentUser.getId());
        return Result.success(submissions);
    }

    /**
     * 批改作业（教师）
     */
    @PutMapping("/submissions/{id}/grade")
    @PreAuthorize("hasRole('TEACHER')")
    public Result<Void> gradeSubmission(@PathVariable Long id,
                                        @Valid @RequestBody GradeRequest request) {
        User currentUser = getCurrentUser();
        submissionService.gradeSubmission(
                id,
                currentUser.getId(),
                request.getScore(),
                request.getFeedback()
        );
        return Result.success("批改成功", null);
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
