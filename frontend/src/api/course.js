import request from '@/utils/request'

// 获取课程列表
export const getCourseList = (params) => {
  return request({
    url: '/courses',
    method: 'get',
    params
  })
}

// 获取课程详情
export const getCourseDetail = (id) => {
  return request({
    url: `/courses/${id}`,
    method: 'get'
  })
}

// 创建课程
export const createCourse = (data) => {
  return request({
    url: '/courses',
    method: 'post',
    data
  })
}

// 更新课程
export const updateCourse = (id, data) => {
  return request({
    url: `/courses/${id}`,
    method: 'put',
    data
  })
}

// 删除课程
export const deleteCourse = (id) => {
  return request({
    url: `/courses/${id}`,
    method: 'delete'
  })
}

// 添加章节
export const addChapter = (courseId, data) => {
  return request({
    url: `/courses/${courseId}/chapters`,
    method: 'post',
    data
  })
}

// 添加课时
export const addLesson = (chapterId, data) => {
  return request({
    url: `/chapters/${chapterId}/lessons`,
    method: 'post',
    data
  })
}
