package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.education.entity.Announcement;
import com.education.exception.BusinessException;
import com.education.mapper.AnnouncementMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AnnouncementService {

    @Autowired
    private AnnouncementMapper announcementMapper;

    @Autowired
    private CourseService courseService;

    /**
     * 发布公告
     */
    @Transactional
    public Long createAnnouncement(Long courseId, Long teacherId, String title, String content) {
        // 验证课程权限
        courseService.validateCoursePermission(courseId, teacherId);

        Announcement announcement = new Announcement();
        announcement.setCourseId(courseId);
        announcement.setTitle(title);
        announcement.setContent(content);

        announcementMapper.insert(announcement);
        return announcement.getId();
    }

    /**
     * 更新公告
     */
    @Transactional
    public void updateAnnouncement(Long announcementId, Long teacherId, String title, String content) {
        Announcement announcement = announcementMapper.selectById(announcementId);
        if (announcement == null) {
            throw new BusinessException("公告不存在");
        }

        // 验证课程权限
        courseService.validateCoursePermission(announcement.getCourseId(), teacherId);

        if (title != null) {
            announcement.setTitle(title);
        }
        if (content != null) {
            announcement.setContent(content);
        }

        announcementMapper.updateById(announcement);
    }

    /**
     * 删除公告
     */
    @Transactional
    public void deleteAnnouncement(Long announcementId, Long teacherId) {
        Announcement announcement = announcementMapper.selectById(announcementId);
        if (announcement == null) {
            throw new BusinessException("公告不存在");
        }

        // 验证课程权限
        courseService.validateCoursePermission(announcement.getCourseId(), teacherId);

        announcementMapper.deleteById(announcementId);
    }

    /**
     * 获取课程公告列表
     */
    public List<Announcement> getCourseAnnouncements(Long courseId) {
        return announcementMapper.selectList(
                new LambdaQueryWrapper<Announcement>()
                        .eq(Announcement::getCourseId, courseId)
                        .orderByDesc(Announcement::getCreateTime)
        );
    }
}
