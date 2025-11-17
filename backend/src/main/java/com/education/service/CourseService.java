package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.education.entity.Course;
import com.education.entity.User;
import com.education.exception.BusinessException;
import com.education.mapper.CourseMapper;
import com.education.mapper.UserMapper;
import com.education.mapper.EnrollmentMapper;
import com.education.mapper.CommentMapper;
import com.education.mapper.LearningProgressMapper;
import com.education.vo.CourseVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseService {

    @Autowired
    private CourseMapper courseMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ChapterService chapterService;

    @Autowired
    private LessonService lessonService;

    @Autowired
    private EnrollmentMapper enrollmentMapper;

    @Autowired
    private CommentMapper commentMapper;

    /**
     * 创建课程
     */
    @Transactional
    @org.springframework.cache.annotation.CacheEvict(value = "courseList", allEntries = true)
    public Long createCourse(Long teacherId, String title, String description, 
                            String coverImage, String category) {
        Course course = new Course();
        course.setTitle(title);
        course.setDescription(description);
        course.setCoverImage(coverImage);
        course.setCategory(category);
        course.setTeacherId(teacherId);
        course.setEnrollmentCount(0);
        course.setStatus(0);  // 默认草稿状态

        courseMapper.insert(course);
        return course.getId();
    }

    /**
     * 更新课程
     */
    @Transactional
    @org.springframework.cache.annotation.CacheEvict(value = {"courseList", "courseDetail"}, allEntries = true)
    public void updateCourse(Long courseId, Long teacherId, String title, String description,
                            String coverImage, String category, Integer status) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new BusinessException("课程不存在");
        }

        // 验证权限
        if (!course.getTeacherId().equals(teacherId)) {
            throw new BusinessException(403, "无权限修改此课程");
        }

        if (title != null) {
            course.setTitle(title);
        }
        if (description != null) {
            course.setDescription(description);
        }
        if (coverImage != null) {
            course.setCoverImage(coverImage);
        }
        if (category != null) {
            course.setCategory(category);
        }
        if (status != null) {
            course.setStatus(status);
        }

        courseMapper.updateById(course);
    }

    /**
     * 删除课程（软删除）
     */
    @Transactional
    public void deleteCourse(Long courseId, Long teacherId) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new BusinessException("课程不存在");
        }

        // 验证权限
        if (!course.getTeacherId().equals(teacherId)) {
            throw new BusinessException(403, "无权限删除此课程");
        }

        course.setStatus(-1);  // 标记为已删除
        courseMapper.updateById(course);
    }

    /**
     * 查询课程列表（分页、搜索、筛选）
     */
    @org.springframework.cache.annotation.Cacheable(value = "courseList", key = "#pageNum + '-' + #pageSize + '-' + #keyword + '-' + #category", unless = "#result == null")
    public Page<CourseVO> getCourseList(int pageNum, int pageSize, String keyword, String category) {
        Page<Course> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Course::getStatus, 1);  // 只查询已发布的课程

        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like(Course::getTitle, keyword)
                    .or()
                    .like(Course::getDescription, keyword));
        }

        if (category != null && !category.isEmpty()) {
            wrapper.eq(Course::getCategory, category);
        }

        wrapper.orderByDesc(Course::getCreateTime);

        Page<Course> coursePage = courseMapper.selectPage(page, wrapper);

        // 转换为VO
        Page<CourseVO> voPage = new Page<>(pageNum, pageSize, coursePage.getTotal());
        voPage.setRecords(coursePage.getRecords().stream().map(course -> {
            CourseVO vo = new CourseVO();
            BeanUtils.copyProperties(course, vo);

            // 查询教师姓名
            User teacher = userMapper.selectById(course.getTeacherId());
            if (teacher != null) {
                vo.setTeacherName(teacher.getNickname());
            }

            return vo;
        }).collect(java.util.stream.Collectors.toList()));

        return voPage;
    }

    /**
     * 根据ID获取课程
     */
    public Course getCourseById(Long courseId) {
        Course course = courseMapper.selectById(courseId);
        if (course == null || course.getStatus() == -1) {
            throw new BusinessException("课程不存在");
        }
        return course;
    }

    /**
     * 验证课程权限
     */
    public void validateCoursePermission(Long courseId, Long teacherId) {
        Course course = getCourseById(courseId);
        if (!course.getTeacherId().equals(teacherId)) {
            throw new BusinessException(403, "无权限操作此课程");
        }
    }

    /**
     * 获取课程详情
     */
    @org.springframework.cache.annotation.Cacheable(value = "courseDetail", key = "#courseId + '-' + #studentId", unless = "#result == null")
    public com.education.vo.CourseDetailVO getCourseDetail(Long courseId, Long studentId) {
        Course course = getCourseById(courseId);

        com.education.vo.CourseDetailVO vo = new com.education.vo.CourseDetailVO();
        BeanUtils.copyProperties(course, vo);

        // 查询教师姓名
        User teacher = userMapper.selectById(course.getTeacherId());
        if (teacher != null) {
            vo.setTeacherName(teacher.getNickname());
        }

        // 查询章节和课时
        java.util.List<com.education.entity.Chapter> chapters = chapterService.getChaptersByCourseId(courseId);
        java.util.List<com.education.vo.ChapterVO> chapterVOs = new java.util.ArrayList<>();

        for (com.education.entity.Chapter chapter : chapters) {
            com.education.vo.ChapterVO chapterVO = new com.education.vo.ChapterVO();
            BeanUtils.copyProperties(chapter, chapterVO);

            // 查询课时
            java.util.List<com.education.entity.Lesson> lessons = lessonService.getLessonsByChapterId(chapter.getId());
            java.util.List<com.education.vo.LessonVO> lessonVOs = new java.util.ArrayList<>();

            for (com.education.entity.Lesson lesson : lessons) {
                com.education.vo.LessonVO lessonVO = new com.education.vo.LessonVO();
                BeanUtils.copyProperties(lesson, lessonVO);
                lessonVO.setIsCompleted(false);  // 默认未完成，后续可以查询学习进度
                lessonVOs.add(lessonVO);
            }

            chapterVO.setLessons(lessonVOs);
            chapterVOs.add(chapterVO);
        }

        vo.setChapters(chapterVOs);

        // 查询是否已选课
        if (studentId != null) {
            com.education.entity.Enrollment enrollment = enrollmentMapper.selectOne(
                    new LambdaQueryWrapper<com.education.entity.Enrollment>()
                            .eq(com.education.entity.Enrollment::getStudentId, studentId)
                            .eq(com.education.entity.Enrollment::getCourseId, courseId)
            );
            vo.setIsEnrolled(enrollment != null);
        } else {
            vo.setIsEnrolled(false);
        }

        // 查询平均评分
        Double avgRating = commentMapper.getAverageRating(courseId);
        vo.setAverageRating(avgRating != null ? avgRating : 0.0);

        return vo;
    }
}
