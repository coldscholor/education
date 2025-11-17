package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.education.entity.Assignment;
import com.education.entity.Submission;
import com.education.exception.BusinessException;
import com.education.mapper.AssignmentMapper;
import com.education.mapper.SubmissionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionMapper submissionMapper;

    @Autowired
    private AssignmentMapper assignmentMapper;

    @Autowired
    private CourseService courseService;

    /**
     * 提交作业
     */
    @Transactional
    public void submitAssignment(Long assignmentId, Long studentId, String content, String attachment) {
        Assignment assignment = assignmentMapper.selectById(assignmentId);
        if (assignment == null) {
            throw new BusinessException("作业不存在");
        }

        // 检查是否已提交
        Submission existSubmission = submissionMapper.selectOne(
                new LambdaQueryWrapper<Submission>()
                        .eq(Submission::getAssignmentId, assignmentId)
                        .eq(Submission::getStudentId, studentId)
        );
        if (existSubmission != null) {
            throw new BusinessException("已提交过该作业");
        }

        // 判断是否逾期
        LocalDateTime now = LocalDateTime.now();
        boolean isLate = assignment.getDeadline() != null && now.isAfter(assignment.getDeadline());

        Submission submission = new Submission();
        submission.setAssignmentId(assignmentId);
        submission.setStudentId(studentId);
        submission.setContent(content);
        submission.setAttachment(attachment);
        submission.setIsLate(isLate ? 1 : 0);

        submissionMapper.insert(submission);
    }

    /**
     * 批改作业
     */
    @Transactional
    public void gradeSubmission(Long submissionId, Long teacherId, Integer score, String feedback) {
        Submission submission = submissionMapper.selectById(submissionId);
        if (submission == null) {
            throw new BusinessException("提交记录不存在");
        }

        Assignment assignment = assignmentMapper.selectById(submission.getAssignmentId());
        if (assignment == null) {
            throw new BusinessException("作业不存在");
        }

        // 验证教师权限
        courseService.validateCoursePermission(assignment.getCourseId(), teacherId);

        submission.setScore(score);
        submission.setFeedback(feedback);
        submission.setGradeTime(LocalDateTime.now());

        submissionMapper.updateById(submission);
    }

    /**
     * 查询作业提交列表
     */
    public List<Submission> getSubmissionsByAssignment(Long assignmentId, Long teacherId) {
        Assignment assignment = assignmentMapper.selectById(assignmentId);
        if (assignment == null) {
            throw new BusinessException("作业不存在");
        }

        // 验证教师权限
        courseService.validateCoursePermission(assignment.getCourseId(), teacherId);

        return submissionMapper.selectList(
                new LambdaQueryWrapper<Submission>()
                        .eq(Submission::getAssignmentId, assignmentId)
                        .orderByDesc(Submission::getSubmitTime)
        );
    }
}
