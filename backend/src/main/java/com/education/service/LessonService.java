package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.education.entity.Chapter;
import com.education.entity.Lesson;
import com.education.exception.BusinessException;
import com.education.mapper.ChapterMapper;
import com.education.mapper.LessonMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LessonService {

    @Autowired
    private LessonMapper lessonMapper;

    @Autowired
    private ChapterMapper chapterMapper;

    @Autowired
    private CourseService courseService;

    /**
     * 添加课时
     */
    @Transactional
    public Long addLesson(Long chapterId, Long teacherId, String title, 
                         String videoUrl, Integer duration, Integer sortOrder) {
        Chapter chapter = chapterMapper.selectById(chapterId);
        if (chapter == null) {
            throw new BusinessException("章节不存在");
        }

        // 验证课程权限
        courseService.validateCoursePermission(chapter.getCourseId(), teacherId);

        Lesson lesson = new Lesson();
        lesson.setChapterId(chapterId);
        lesson.setTitle(title);
        lesson.setVideoUrl(videoUrl);
        lesson.setDuration(duration);
        lesson.setSortOrder(sortOrder != null ? sortOrder : 0);

        lessonMapper.insert(lesson);
        return lesson.getId();
    }

    /**
     * 更新课时
     */
    @Transactional
    public void updateLesson(Long lessonId, Long teacherId, String title,
                            String videoUrl, Integer duration, Integer sortOrder) {
        Lesson lesson = lessonMapper.selectById(lessonId);
        if (lesson == null) {
            throw new BusinessException("课时不存在");
        }

        Chapter chapter = chapterMapper.selectById(lesson.getChapterId());
        if (chapter == null) {
            throw new BusinessException("章节不存在");
        }

        // 验证课程权限
        courseService.validateCoursePermission(chapter.getCourseId(), teacherId);

        if (title != null) {
            lesson.setTitle(title);
        }
        if (videoUrl != null) {
            lesson.setVideoUrl(videoUrl);
        }
        if (duration != null) {
            lesson.setDuration(duration);
        }
        if (sortOrder != null) {
            lesson.setSortOrder(sortOrder);
        }

        lessonMapper.updateById(lesson);
    }

    /**
     * 删除课时
     */
    @Transactional
    public void deleteLesson(Long lessonId, Long teacherId) {
        Lesson lesson = lessonMapper.selectById(lessonId);
        if (lesson == null) {
            throw new BusinessException("课时不存在");
        }

        Chapter chapter = chapterMapper.selectById(lesson.getChapterId());
        if (chapter == null) {
            throw new BusinessException("章节不存在");
        }

        // 验证课程权限
        courseService.validateCoursePermission(chapter.getCourseId(), teacherId);

        lessonMapper.deleteById(lessonId);
    }

    /**
     * 根据章节ID查询课时列表
     */
    public List<Lesson> getLessonsByChapterId(Long chapterId) {
        return lessonMapper.selectList(
                new LambdaQueryWrapper<Lesson>()
                        .eq(Lesson::getChapterId, chapterId)
                        .orderByAsc(Lesson::getSortOrder)
        );
    }

    /**
     * 根据ID获取课时
     */
    public Lesson getLessonById(Long lessonId) {
        Lesson lesson = lessonMapper.selectById(lessonId);
        if (lesson == null) {
            throw new BusinessException("课时不存在");
        }
        return lesson;
    }
}
