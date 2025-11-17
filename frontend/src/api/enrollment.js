import request from '@/utils/request'

// 选修课程
export const enrollCourse = (courseId) => {
  return request({
    url: `/enrollments/${courseId}`,
    method: 'post'
  })
}

// 退选课程
export const unenrollCourse = (courseId) => {
  return request({
    url: `/enrollments/${courseId}`,
    method: 'delete'
  })
}

// 获取我的课程列表
export const getMyCourses = () => {
  return request({
    url: '/enrollments/my-courses',
    method: 'get'
  })
}

// 获取课程学习进度
export const getCourseProgress = (courseId) => {
  return request({
    url: `/learning/courses/${courseId}/progress`,
    method: 'get'
  })
}

// 标记课时完成
export const completeLesson = (lessonId) => {
  return request({
    url: `/learning/lessons/${lessonId}/complete`,
    method: 'post'
  })
}
