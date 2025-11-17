package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.education.entity.Chapter;
import com.education.exception.BusinessException;
import com.education.mapper.ChapterMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ChapterService {

    @Autowired
    private ChapterMapper chapterMapper;

    @Autowired
    private CourseService courseService;

    /**
     * 添加章节
     */
    @Transactional
    public Long addChapter(Long courseId, Long teacherId, String title, Integer sortOrder) {
        // 验证课程权限
        courseService.validateCoursePermission(courseId, teacherId);

        Chapter chapter = new Chapter();
        chapter.setCourseId(courseId);
        chapter.setTitle(title);
        chapter.setSortOrder(sortOrder != null ? sortOrder : 0);

        chapterMapper.insert(chapter);
        return chapter.getId();
    }

    /**
     * 更新章节
     */
    @Transactional
    public void updateChapter(Long chapterId, Long teacherId, String title, Integer sortOrder) {
        Chapter chapter = chapterMapper.selectById(chapterId);
        if (chapter == null) {
            throw new BusinessException("章节不存在");
        }

        // 验证课程权限
        courseService.validateCoursePermission(chapter.getCourseId(), teacherId);

        if (title != null) {
            chapter.setTitle(title);
        }
        if (sortOrder != null) {
            chapter.setSortOrder(sortOrder);
        }

        chapterMapper.updateById(chapter);
    }

    /**
     * 删除章节
     */
    @Transactional
    public void deleteChapter(Long chapterId, Long teacherId) {
        Chapter chapter = chapterMapper.selectById(chapterId);
        if (chapter == null) {
            throw new BusinessException("章节不存在");
        }

        // 验证课程权限
        courseService.validateCoursePermission(chapter.getCourseId(), teacherId);

        chapterMapper.deleteById(chapterId);
    }

    /**
     * 根据课程ID查询章节列表
     */
    public List<Chapter> getChaptersByCourseId(Long courseId) {
        return chapterMapper.selectList(
                new LambdaQueryWrapper<Chapter>()
                        .eq(Chapter::getCourseId, courseId)
                        .orderByAsc(Chapter::getSortOrder)
        );
    }
}
