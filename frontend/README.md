# 在线教育平台 - 前端项目

基于 Vue 3 + Vite + Element Plus 的在线教育平台前端

## 技术栈

- Vue 3.3
- Vite 4.4
- Vue Router 4.2
- Pinia 2.1
- Element Plus 2.3
- Axios 1.5
- Video.js 8.5

## 项目结构

```
frontend/
├── src/
│   ├── api/                 # API接口
│   │   ├── auth.js         # 认证接口
│   │   ├── course.js       # 课程接口
│   │   └── enrollment.js   # 选课接口
│   ├── assets/             # 静态资源
│   ├── components/         # 公共组件
│   ├── views/              # 页面组件
│   │   ├── Layout.vue      # 布局组件
│   │   ├── Home.vue        # 首页
│   │   ├── Login.vue       # 登录页
│   │   ├── Register.vue    # 注册页
│   │   ├── CourseList.vue  # 课程列表
│   │   ├── CourseDetail.vue # 课程详情
│   │   ├── MyCourses.vue   # 我的课程
│   │   ├── CourseLearn.vue # 课程学习
│   │   ├── Profile.vue     # 个人中心
│   │   ├── teacher/        # 教师页面
│   │   └── admin/          # 管理员页面
│   ├── router/             # 路由配置
│   ├── store/              # 状态管理
│   │   └── user.js         # 用户状态
│   ├── utils/              # 工具函数
│   │   └── request.js      # Axios封装
│   ├── App.vue
│   └── main.js
├── index.html
├── vite.config.js
└── package.json
```

## 已完成的功能

### ✅ 基础架构
- Vite项目配置
- Vue Router路由配置
- Pinia状态管理
- Axios请求封装
- Element Plus UI组件库

### ✅ 用户认证
- 登录页面
- 注册页面
- JWT Token管理
- 路由守卫

### ✅ 布局组件
- 顶部导航栏
- 用户信息展示
- 角色权限菜单

### ✅ 首页
- Banner展示
- 热门课程列表

## 待完成的页面

### 课程相关
- [ ] CourseList.vue - 课程列表（搜索、筛选、分页）
- [ ] CourseDetail.vue - 课程详情（章节、课时、评论）
- [ ] MyCourses.vue - 我的课程
- [ ] CourseLearn.vue - 课程学习（视频播放、进度跟踪）

### 用户相关
- [ ] Profile.vue - 个人中心（信息修改、头像上传）

### 教师功能
- [ ] teacher/Dashboard.vue - 教师控制台
- [ ] teacher/CourseManage.vue - 课程管理
- [ ] teacher/AssignmentManage.vue - 作业管理

### 管理员功能
- [ ] admin/Dashboard.vue - 管理员控制台
- [ ] admin/UserManage.vue - 用户管理
- [ ] admin/CourseManage.vue - 课程管理

## 快速开始

### 1. 安装依赖

\`\`\`bash
cd frontend
npm install
\`\`\`

### 2. 启动开发服务器

\`\`\`bash
npm run dev
\`\`\`

访问：http://localhost:3000

### 3. 构建生产版本

\`\`\`bash
npm run build
\`\`\`

## 开发说明

### API代理配置

开发环境下，所有 `/api` 和 `/files` 请求会被代理到后端服务器（http://localhost:8080）

### 路由守卫

- 需要认证的路由会自动跳转到登录页
- 角色权限验证（STUDENT、TEACHER、ADMIN）

### 状态管理

使用 Pinia 管理全局状态：
- 用户信息
- 登录状态
- Token管理

### 样式规范

- 使用 Element Plus 组件库
- 响应式布局
- 统一的颜色和间距

## 注意事项

1. 确保后端服务已启动（http://localhost:8080）
2. Token存储在localStorage中
3. 所有API请求自动携带Token
4. 401错误会自动跳转到登录页
