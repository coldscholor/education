package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.education.entity.Assignment;
import com.education.entity.Submission;
import com.education.exception.BusinessException;
import com.education.mapper.AssignmentMapper;
import com.education.mapper.SubmissionMapper;
import com.education.vo.AssignmentVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AssignmentService {

    @Autowired
    private AssignmentMapper assignmentMapper;

    @Autowired
    private SubmissionMapper submissionMapper;

    @Autowired
    private CourseService courseService;

    /**
     * 发布作业
     */
    @Transactional
    public Long createAssignment(Long courseId, Long teacherId, String title, 
                                 String content, LocalDateTime deadline) {
        // 验证课程权限
        courseService.validateCoursePermission(courseId, teacherId);

        Assignment assignment = new Assignment();
        assignment.setCourseId(courseId);
        assignment.setTitle(title);
        assignment.setContent(content);
        assignment.setDeadline(deadline);

        assignmentMapper.insert(assignment);
        return assignment.getId();
    }

    /**
     * 查询课程作业列表
     */
    public List<AssignmentVO> getAssignmentsByCourse(Long courseId, Long studentId) {
        List<Assignment> assignments = assignmentMapper.selectList(
                new LambdaQueryWrapper<Assignment>()
                        .eq(Assignment::getCourseId, courseId)
                        .orderByDesc(Assignment::getCreateTime)
        );

        return assignments.stream().map(assignment -> {
            AssignmentVO vo = new AssignmentVO();
            BeanUtils.copyProperties(assignment, vo);

            if (studentId != null) {
                // 查询提交状态
                Submission submission = submissionMapper.selectOne(
                        new LambdaQueryWrapper<Submission>()
                                .eq(Submission::getAssignmentId, assignment.getId())
                                .eq(Submission::getStudentId, studentId)
                );

                vo.setIsSubmitted(submission != null);
                vo.setIsGraded(submission != null && submission.getScore() != null);
                if (submission != null) {
                    vo.setScore(submission.getScore());
                }
            }

            return vo;
        }).collect(Collectors.toList());
    }

    /**
     * 获取作业详情
     */
    public Assignment getAssignmentById(Long assignmentId) {
        Assignment assignment = assignmentMapper.selectById(assignmentId);
        if (assignment == null) {
            throw new BusinessException("作业不存在");
        }
        return assignment;
    }
}
