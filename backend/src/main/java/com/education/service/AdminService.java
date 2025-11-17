package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.education.entity.Course;
import com.education.entity.User;
import com.education.exception.BusinessException;
import com.education.mapper.CourseMapper;
import com.education.mapper.EnrollmentMapper;
import com.education.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class AdminService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private CourseMapper courseMapper;

    @Autowired
    private EnrollmentMapper enrollmentMapper;

    /**
     * 查询用户列表（分页、筛选）
     */
    public Page<User> getUserList(int pageNum, int pageSize, String role, Integer status) {
        Page<User> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (role != null && !role.isEmpty()) {
            wrapper.eq(User::getRole, role);
        }
        if (status != null) {
            wrapper.eq(User::getStatus, status);
        }
        wrapper.orderByDesc(User::getCreateTime);

        return userMapper.selectPage(page, wrapper);
    }

    /**
     * 禁用/启用用户
     */
    @Transactional
    public void updateUserStatus(Long userId, Integer status) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }

        user.setStatus(status);
        userMapper.updateById(user);
    }

    /**
     * 查询所有课程（包括已删除）
     */
    public Page<Course> getAllCourses(int pageNum, int pageSize) {
        Page<Course> page = new Page<>(pageNum, pageSize);
        return courseMapper.selectPage(page, new LambdaQueryWrapper<Course>()
                .orderByDesc(Course::getCreateTime));
    }

    /**
     * 删除课程（管理员）
     */
    @Transactional
    public void deleteCourse(Long courseId) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new BusinessException("课程不存在");
        }

        course.setStatus(-1);
        courseMapper.updateById(course);
    }

    /**
     * 获取平台统计数据
     */
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();

        // 用户总数
        Long userCount = userMapper.selectCount(null);
        stats.put("userCount", userCount);

        // 课程总数
        Long courseCount = courseMapper.selectCount(
                new LambdaQueryWrapper<Course>().ne(Course::getStatus, -1)
        );
        stats.put("courseCount", courseCount);

        // 选课总数
        Long enrollmentCount = enrollmentMapper.selectCount(null);
        stats.put("enrollmentCount", enrollmentCount);

        // 学生数
        Long studentCount = userMapper.selectCount(
                new LambdaQueryWrapper<User>().eq(User::getRole, "STUDENT")
        );
        stats.put("studentCount", studentCount);

        // 教师数
        Long teacherCount = userMapper.selectCount(
                new LambdaQueryWrapper<User>().eq(User::getRole, "TEACHER")
        );
        stats.put("teacherCount", teacherCount);

        return stats;
    }
}
