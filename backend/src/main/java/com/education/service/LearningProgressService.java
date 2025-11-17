package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.education.entity.Chapter;
import com.education.entity.LearningProgress;
import com.education.entity.Lesson;
import com.education.exception.BusinessException;
import com.education.mapper.ChapterMapper;
import com.education.mapper.LearningProgressMapper;
import com.education.mapper.LessonMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LearningProgressService {

    @Autowired
    private LearningProgressMapper progressMapper;

    @Autowired
    private LessonMapper lessonMapper;

    @Autowired
    private ChapterMapper chapterMapper;

    @Autowired
    private EnrollmentService enrollmentService;

    /**
     * 标记课时完成
     */
    @Transactional
    public void completeLesson(Long studentId, Long lessonId) {
        // 验证课时存在
        Lesson lesson = lessonMapper.selectById(lessonId);
        if (lesson == null) {
            throw new BusinessException("课时不存在");
        }

        // 获取课程ID
        Chapter chapter = chapterMapper.selectById(lesson.getChapterId());
        if (chapter == null) {
            throw new BusinessException("章节不存在");
        }

        // 验证是否已选课
        if (!enrollmentService.isEnrolled(studentId, chapter.getCourseId())) {
            throw new BusinessException("请先选修该课程");
        }

        // 查询是否已有进度记录
        LearningProgress progress = progressMapper.selectOne(
                new LambdaQueryWrapper<LearningProgress>()
                        .eq(LearningProgress::getStudentId, studentId)
                        .eq(LearningProgress::getLessonId, lessonId)
        );

        if (progress == null) {
            // 创建新记录
            progress = new LearningProgress();
            progress.setStudentId(studentId);
            progress.setLessonId(lessonId);
            progress.setIsCompleted(1);
            progress.setCompleteTime(LocalDateTime.now());
            progressMapper.insert(progress);
        } else if (progress.getIsCompleted() == 0) {
            // 更新为已完成
            progress.setIsCompleted(1);
            progress.setCompleteTime(LocalDateTime.now());
            progressMapper.updateById(progress);
        }
    }

    /**
     * 获取课程学习进度
     */
    public Map<String, Object> getCourseProgress(Long studentId, Long courseId) {
        // 验证是否已选课
        if (!enrollmentService.isEnrolled(studentId, courseId)) {
            throw new BusinessException("未选修该课程");
        }

        // 查询课程所有章节
        List<Chapter> chapters = chapterMapper.selectList(
                new LambdaQueryWrapper<Chapter>()
                        .eq(Chapter::getCourseId, courseId)
        );

        int totalLessons = 0;
        int completedLessons = 0;

        // 统计所有课时和已完成课时
        for (Chapter chapter : chapters) {
            List<Lesson> lessons = lessonMapper.selectList(
                    new LambdaQueryWrapper<Lesson>()
                            .eq(Lesson::getChapterId, chapter.getId())
            );

            totalLessons += lessons.size();

            for (Lesson lesson : lessons) {
                LearningProgress progress = progressMapper.selectOne(
                        new LambdaQueryWrapper<LearningProgress>()
                                .eq(LearningProgress::getStudentId, studentId)
                                .eq(LearningProgress::getLessonId, lesson.getId())
                                .eq(LearningProgress::getIsCompleted, 1)
                );
                if (progress != null) {
                    completedLessons++;
                }
            }
        }

        // 计算进度百分比
        double progressPercentage = totalLessons > 0 
                ? (double) completedLessons / totalLessons * 100 
                : 0.0;

        Map<String, Object> result = new HashMap<>();
        result.put("totalLessons", totalLessons);
        result.put("completedLessons", completedLessons);
        result.put("progressPercentage", Math.round(progressPercentage * 100.0) / 100.0);

        return result;
    }

    /**
     * 检查课时是否已完成
     */
    public boolean isLessonCompleted(Long studentId, Long lessonId) {
        LearningProgress progress = progressMapper.selectOne(
                new LambdaQueryWrapper<LearningProgress>()
                        .eq(LearningProgress::getStudentId, studentId)
                        .eq(LearningProgress::getLessonId, lessonId)
                        .eq(LearningProgress::getIsCompleted, 1)
        );
        return progress != null;
    }
}
