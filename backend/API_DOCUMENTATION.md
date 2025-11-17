# 在线教育平台 API 文档

## 基础信息

- **Base URL**: `http://localhost:8080`
- **认证方式**: JWT Token (Bearer Token)
- **请求头**: `Authorization: Bearer {token}`

## 1. 认证接口

### 1.1 用户注册
- **URL**: `POST /api/auth/register`
- **权限**: 无需认证
- **请求体**:
```json
{
  "username": "string",
  "password": "string",
  "email": "string",
  "nickname": "string",
  "role": "STUDENT|TEACHER"
}
```

### 1.2 用户登录
- **URL**: `POST /api/auth/login`
- **权限**: 无需认证
- **请求体**:
```json
{
  "username": "string",
  "password": "string"
}
```
- **响应**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "token": "string",
    "username": "string",
    "role": "string",
    "nickname": "string"
  }
}
```

### 1.3 获取当前用户信息
- **URL**: `GET /api/auth/info`
- **权限**: 需要认证

### 1.4 登出
- **URL**: `POST /api/auth/logout`
- **权限**: 需要认证

## 2. 用户管理接口

### 2.1 获取个人信息
- **URL**: `GET /api/users/profile`
- **权限**: 需要认证

### 2.2 更新个人信息
- **URL**: `PUT /api/users/profile`
- **权限**: 需要认证
- **请求体**:
```json
{
  "nickname": "string",
  "email": "string"
}
```

### 2.3 修改密码
- **URL**: `PUT /api/users/password`
- **权限**: 需要认证
- **请求体**:
```json
{
  "oldPassword": "string",
  "newPassword": "string"
}
```

## 3. 文件上传接口

### 3.1 上传头像
- **URL**: `POST /api/files/upload/avatar`
- **权限**: 需要认证
- **请求**: multipart/form-data, 字段名: file

### 3.2 上传图片
- **URL**: `POST /api/files/upload/image`
- **权限**: 需要认证

### 3.3 上传视频
- **URL**: `POST /api/files/upload/video`
- **权限**: 需要认证

### 3.4 上传文档
- **URL**: `POST /api/files/upload/document`
- **权限**: 需要认证

## 4. 课程管理接口

### 4.1 创建课程
- **URL**: `POST /api/courses`
- **权限**: TEACHER
- **请求体**:
```json
{
  "title": "string",
  "description": "string",
  "coverImage": "string",
  "category": "string"
}
```

### 4.2 更新课程
- **URL**: `PUT /api/courses/{id}`
- **权限**: TEACHER（课程创建者）

### 4.3 删除课程
- **URL**: `DELETE /api/courses/{id}`
- **权限**: TEACHER（课程创建者）

### 4.4 查询课程列表
- **URL**: `GET /api/courses?pageNum=1&pageSize=10&keyword=&category=`
- **权限**: 无需认证

### 4.5 获取课程详情
- **URL**: `GET /api/courses/{id}`
- **权限**: 无需认证

## 5. 章节和课时管理

### 5.1 添加章节
- **URL**: `POST /api/courses/{courseId}/chapters`
- **权限**: TEACHER

### 5.2 更新章节
- **URL**: `PUT /api/chapters/{id}`
- **权限**: TEACHER

### 5.3 删除章节
- **URL**: `DELETE /api/chapters/{id}`
- **权限**: TEACHER

### 5.4 添加课时
- **URL**: `POST /api/chapters/{chapterId}/lessons`
- **权限**: TEACHER

### 5.5 更新课时
- **URL**: `PUT /api/lessons/{id}`
- **权限**: TEACHER

### 5.6 删除课时
- **URL**: `DELETE /api/lessons/{id}`
- **权限**: TEACHER

### 5.7 获取课时视频信息
- **URL**: `GET /api/lessons/{id}/video`
- **权限**: 需要认证

## 6. 选课与学习进度

### 6.1 选修课程
- **URL**: `POST /api/enrollments/{courseId}`
- **权限**: STUDENT

### 6.2 退选课程
- **URL**: `DELETE /api/enrollments/{courseId}`
- **权限**: STUDENT

### 6.3 获取我的课程列表
- **URL**: `GET /api/enrollments/my-courses`
- **权限**: STUDENT

### 6.4 标记课时完成
- **URL**: `POST /api/learning/lessons/{lessonId}/complete`
- **权限**: STUDENT

### 6.5 获取课程学习进度
- **URL**: `GET /api/learning/courses/{courseId}/progress`
- **权限**: STUDENT

## 7. 作业管理

### 7.1 发布作业
- **URL**: `POST /api/courses/{courseId}/assignments`
- **权限**: TEACHER

### 7.2 获取课程作业列表
- **URL**: `GET /api/courses/{courseId}/assignments`
- **权限**: 需要认证

### 7.3 获取作业详情
- **URL**: `GET /api/assignments/{id}`
- **权限**: 需要认证

### 7.4 提交作业
- **URL**: `POST /api/assignments/{id}/submit`
- **权限**: STUDENT

### 7.5 获取作业提交列表
- **URL**: `GET /api/assignments/{id}/submissions`
- **权限**: TEACHER

### 7.6 批改作业
- **URL**: `PUT /api/submissions/{id}/grade`
- **权限**: TEACHER

## 8. 评论互动

### 8.1 发表课程评论
- **URL**: `POST /api/courses/{courseId}/comments`
- **权限**: 需要认证
- **请求体**:
```json
{
  "content": "string",
  "rating": 5,
  "parentId": null
}
```

### 8.2 获取课程评论列表
- **URL**: `GET /api/courses/{courseId}/comments?pageNum=1&pageSize=10`
- **权限**: 无需认证

### 8.3 回复评论
- **URL**: `POST /api/comments/{id}/reply`
- **权限**: 需要认证

### 8.4 删除评论
- **URL**: `DELETE /api/comments/{id}`
- **权限**: 需要认证（评论作者）

## 9. 公告管理

### 9.1 发布公告
- **URL**: `POST /api/courses/{courseId}/announcements`
- **权限**: TEACHER

### 9.2 获取课程公告列表
- **URL**: `GET /api/courses/{courseId}/announcements`
- **权限**: 无需认证

### 9.3 更新公告
- **URL**: `PUT /api/announcements/{id}`
- **权限**: TEACHER

### 9.4 删除公告
- **URL**: `DELETE /api/announcements/{id}`
- **权限**: TEACHER

## 10. 管理员功能

### 10.1 查询用户列表
- **URL**: `GET /api/admin/users?pageNum=1&pageSize=10&role=&status=`
- **权限**: ADMIN

### 10.2 禁用/启用用户
- **URL**: `PUT /api/admin/users/{id}/status?status=0`
- **权限**: ADMIN

### 10.3 查询所有课程
- **URL**: `GET /api/admin/courses?pageNum=1&pageSize=10`
- **权限**: ADMIN

### 10.4 删除课程
- **URL**: `DELETE /api/admin/courses/{id}`
- **权限**: ADMIN

### 10.5 获取平台统计数据
- **URL**: `GET /api/admin/statistics`
- **权限**: ADMIN
- **响应**:
```json
{
  "userCount": 100,
  "courseCount": 50,
  "enrollmentCount": 200,
  "studentCount": 80,
  "teacherCount": 20
}
```

## 错误码说明

- **200**: 成功
- **400**: 请求参数错误
- **401**: 未认证
- **403**: 无权限
- **404**: 资源不存在
- **500**: 服务器内部错误

## 注意事项

1. 所有需要认证的接口都需要在请求头中携带 JWT Token
2. Token 格式: `Authorization: Bearer {token}`
3. Token 有效期为 24 小时
4. 文件上传限制：
   - 图片：JPG、PNG、GIF，最大 5MB
   - 视频：MP4、AVI、MOV，最大 500MB
5. 分页参数默认值：pageNum=1, pageSize=10
