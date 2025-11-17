package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.education.entity.Course;
import com.education.entity.Enrollment;
import com.education.entity.User;
import com.education.exception.BusinessException;
import com.education.mapper.CourseMapper;
import com.education.mapper.EnrollmentMapper;
import com.education.mapper.UserMapper;
import com.education.vo.CourseVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentMapper enrollmentMapper;

    @Autowired
    private CourseMapper courseMapper;

    @Autowired
    private UserMapper userMapper;

    /**
     * 选修课程
     */
    @Transactional
    public void enrollCourse(Long studentId, Long courseId) {
        // 验证课程存在
        Course course = courseMapper.selectById(courseId);
        if (course == null || course.getStatus() != 1) {
            throw new BusinessException("课程不存在或未发布");
        }

        // 验证是否已选修
        Enrollment existEnrollment = enrollmentMapper.selectOne(
                new LambdaQueryWrapper<Enrollment>()
                        .eq(Enrollment::getStudentId, studentId)
                        .eq(Enrollment::getCourseId, courseId)
        );
        if (existEnrollment != null) {
            throw new BusinessException("已选修该课程");
        }

        // 创建选课记录
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(studentId);
        enrollment.setCourseId(courseId);
        enrollmentMapper.insert(enrollment);

        // 更新课程选课人数
        course.setEnrollmentCount(course.getEnrollmentCount() + 1);
        courseMapper.updateById(course);
    }

    /**
     * 退选课程
     */
    @Transactional
    public void unenrollCourse(Long studentId, Long courseId) {
        // 验证是否已选修
        Enrollment enrollment = enrollmentMapper.selectOne(
                new LambdaQueryWrapper<Enrollment>()
                        .eq(Enrollment::getStudentId, studentId)
                        .eq(Enrollment::getCourseId, courseId)
        );
        if (enrollment == null) {
            throw new BusinessException("未选修该课程");
        }

        // 删除选课记录
        enrollmentMapper.deleteById(enrollment.getId());

        // 更新课程选课人数
        Course course = courseMapper.selectById(courseId);
        if (course != null && course.getEnrollmentCount() > 0) {
            course.setEnrollmentCount(course.getEnrollmentCount() - 1);
            courseMapper.updateById(course);
        }
    }

    /**
     * 查询我的课程列表
     */
    public List<CourseVO> getMyCourses(Long studentId) {
        // 查询选课记录
        List<Enrollment> enrollments = enrollmentMapper.selectList(
                new LambdaQueryWrapper<Enrollment>()
                        .eq(Enrollment::getStudentId, studentId)
                        .orderByDesc(Enrollment::getEnrollTime)
        );

        // 查询课程信息
        return enrollments.stream().map(enrollment -> {
            Course course = courseMapper.selectById(enrollment.getCourseId());
            if (course == null) {
                return null;
            }

            CourseVO vo = new CourseVO();
            BeanUtils.copyProperties(course, vo);

            // 查询教师姓名
            User teacher = userMapper.selectById(course.getTeacherId());
            if (teacher != null) {
                vo.setTeacherName(teacher.getNickname());
            }

            return vo;
        }).filter(vo -> vo != null).collect(Collectors.toList());
    }

    /**
     * 检查是否已选修
     */
    public boolean isEnrolled(Long studentId, Long courseId) {
        Enrollment enrollment = enrollmentMapper.selectOne(
                new LambdaQueryWrapper<Enrollment>()
                        .eq(Enrollment::getStudentId, studentId)
                        .eq(Enrollment::getCourseId, courseId)
        );
        return enrollment != null;
    }
}
