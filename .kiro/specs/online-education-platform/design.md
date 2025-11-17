# 在线教育平台系统设计文档

## 概述

本系统采用前后端分离架构，前端使用 Vue.js 构建单页应用，后端使用 SpringBoot 提供 RESTful API 服务。系统分为三个主要角色：学生、教师和管理员，提供课程管理、在线学习、作业测验、互动交流等核心功能。

### 技术栈

**前端:**
- Vue 3.x - 渐进式 JavaScript 框架
- Vue Router - 路由管理
- Vuex/Pinia - 状态管理
- Axios - HTTP 客户端
- Element Plus - UI 组件库
- Video.js - 视频播放器

**后端:**
- SpringBoot 2.7+ - 应用框架
- Spring Security + JWT - 认证授权
- MyBatis Plus - ORM 框架
- MySQL 8.0 - 关系型数据库
- Redis - 缓存和会话管理
- OSS/本地存储 - 文件存储

## 系统架构

### 整体架构

```mermaid
graph TB
    subgraph "前端层"
        A[Vue SPA]
    end
    
    subgraph "网关层"
        B[Nginx]
    end
    
    subgraph "应用层"
        C[SpringBoot API]
        D[Spring Security]
    end
    
    subgraph "数据层"
        E[MySQL]
        F[Redis]
        G[文件存储]
    end
    
    A -->|HTTP/HTTPS| B
    B -->|反向代理| C
    C -->|认证授权| D
    C -->|数据持久化| E
    C -->|缓存| F
    C -->|文件读写| G
```

### 分层架构

```
┌─────────────────────────────────────┐
│         Controller Layer            │  接收请求、参数验证、返回响应
├─────────────────────────────────────┤
│          Service Layer              │  业务逻辑处理
├─────────────────────────────────────┤
│           Mapper Layer              │  数据访问层
├─────────────────────────────────────┤
│         Database Layer              │  MySQL 数据库
└─────────────────────────────────────┘
```

## 核心组件与接口

### 1. 认证授权模块

**组件:**
- `JwtTokenProvider`: JWT 令牌生成和验证
- `JwtAuthenticationFilter`: 请求拦截和令牌验证
- `UserDetailsServiceImpl`: 用户信息加载

**接口:**
- `POST /api/auth/register` - 用户注册
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/logout` - 用户登出
- `GET /api/auth/info` - 获取当前用户信息

### 2. 用户管理模块

**组件:**
- `UserController`: 用户相关接口
- `UserService`: 用户业务逻辑
- `UserMapper`: 用户数据访问

**接口:**
- `GET /api/users/profile` - 获取个人信息
- `PUT /api/users/profile` - 更新个人信息
- `PUT /api/users/password` - 修改密码
- `POST /api/users/avatar` - 上传头像
- `GET /api/admin/users` - 管理员查询用户列表
- `PUT /api/admin/users/{id}/status` - 管理员修改用户状态

### 3. 课程管理模块

**组件:**
- `CourseController`: 课程相关接口
- `CourseService`: 课程业务逻辑
- `ChapterService`: 章节业务逻辑
- `LessonService`: 课时业务逻辑

**接口:**
- `POST /api/courses` - 创建课程（教师）
- `PUT /api/courses/{id}` - 更新课程（教师）
- `DELETE /api/courses/{id}` - 删除课程（教师）
- `GET /api/courses` - 查询课程列表（分页、搜索、筛选）
- `GET /api/courses/{id}` - 获取课程详情
- `POST /api/courses/{id}/chapters` - 添加章节
- `POST /api/chapters/{id}/lessons` - 添加课时
- `PUT /api/chapters/{id}` - 更新章节
- `PUT /api/lessons/{id}` - 更新课时
- `DELETE /api/chapters/{id}` - 删除章节
- `DELETE /api/lessons/{id}` - 删除课时

### 4. 选课与学习模块

**组件:**
- `EnrollmentController`: 选课相关接口
- `EnrollmentService`: 选课业务逻辑
- `LearningProgressService`: 学习进度跟踪

**接口:**
- `POST /api/enrollments/{courseId}` - 选修课程
- `DELETE /api/enrollments/{courseId}` - 退选课程
- `GET /api/enrollments/my-courses` - 获取我的课程列表
- `POST /api/learning/lessons/{id}/complete` - 标记课时完成
- `GET /api/learning/courses/{id}/progress` - 获取课程学习进度

### 5. 作业管理模块

**组件:**
- `AssignmentController`: 作业相关接口
- `AssignmentService`: 作业业务逻辑
- `SubmissionService`: 作业提交业务逻辑

**接口:**
- `POST /api/courses/{id}/assignments` - 发布作业（教师）
- `GET /api/courses/{id}/assignments` - 获取课程作业列表
- `GET /api/assignments/{id}` - 获取作业详情
- `POST /api/assignments/{id}/submit` - 提交作业（学生）
- `GET /api/assignments/{id}/submissions` - 获取作业提交列表（教师）
- `PUT /api/submissions/{id}/grade` - 批改作业（教师）

### 6. 测验管理模块

**组件:**
- `ExamController`: 测验相关接口
- `ExamService`: 测验业务逻辑
- `QuestionService`: 题目管理
- `ExamRecordService`: 答题记录

**接口:**
- `POST /api/courses/{id}/exams` - 创建测验（教师）
- `POST /api/exams/{id}/questions` - 添加题目（教师）
- `GET /api/exams/{id}` - 获取测验信息
- `POST /api/exams/{id}/start` - 开始测验（学生）
- `POST /api/exams/{id}/submit` - 提交答案（学生）
- `GET /api/exams/{id}/result` - 获取测验结果

### 7. 评论互动模块

**组件:**
- `CommentController`: 评论相关接口
- `CommentService`: 评论业务逻辑

**接口:**
- `POST /api/courses/{id}/comments` - 发表课程评论
- `GET /api/courses/{id}/comments` - 获取课程评论列表
- `POST /api/comments/{id}/reply` - 回复评论
- `DELETE /api/comments/{id}` - 删除评论

### 8. 公告管理模块

**组件:**
- `AnnouncementController`: 公告相关接口
- `AnnouncementService`: 公告业务逻辑

**接口:**
- `POST /api/courses/{id}/announcements` - 发布公告（教师）
- `GET /api/courses/{id}/announcements` - 获取课程公告列表
- `PUT /api/announcements/{id}` - 更新公告（教师）
- `DELETE /api/announcements/{id}` - 删除公告（教师）

### 9. 文件管理模块

**组件:**
- `FileController`: 文件上传接口
- `FileService`: 文件处理业务逻辑
- `FileStorageService`: 文件存储服务（本地或OSS）

**接口:**
- `POST /api/files/upload/image` - 上传图片
- `POST /api/files/upload/video` - 上传视频
- `POST /api/files/upload/document` - 上传文档
- `GET /api/files/{filename}` - 访问文件

## 数据模型

### 用户表 (user)

```sql
CREATE TABLE user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '加密密码',
    nickname VARCHAR(50) COMMENT '昵称',
    email VARCHAR(100) UNIQUE NOT NULL COMMENT '邮箱',
    avatar VARCHAR(255) COMMENT '头像路径',
    role ENUM('STUDENT', 'TEACHER', 'ADMIN') NOT NULL COMMENT '角色',
    status TINYINT DEFAULT 1 COMMENT '状态：1-正常，0-禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';
```

### 课程表 (course)

```sql
CREATE TABLE course (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL COMMENT '课程标题',
    description TEXT COMMENT '课程简介',
    cover_image VARCHAR(255) COMMENT '封面图片',
    category VARCHAR(50) COMMENT '课程分类',
    teacher_id BIGINT NOT NULL COMMENT '教师ID',
    enrollment_count INT DEFAULT 0 COMMENT '选课人数',
    status TINYINT DEFAULT 1 COMMENT '状态：1-已发布，0-草稿，-1-已删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_teacher (teacher_id),
    INDEX idx_category (category),
    INDEX idx_status (status),
    FOREIGN KEY (teacher_id) REFERENCES user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';
```

### 章节表 (chapter)

```sql
CREATE TABLE chapter (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    course_id BIGINT NOT NULL COMMENT '课程ID',
    title VARCHAR(100) NOT NULL COMMENT '章节标题',
    sort_order INT DEFAULT 0 COMMENT '排序顺序',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_course (course_id),
    FOREIGN KEY (course_id) REFERENCES course(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='章节表';
```

### 课时表 (lesson)

```sql
CREATE TABLE lesson (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    chapter_id BIGINT NOT NULL COMMENT '章节ID',
    title VARCHAR(100) NOT NULL COMMENT '课时标题',
    video_url VARCHAR(255) COMMENT '视频路径',
    duration INT COMMENT '时长（秒）',
    sort_order INT DEFAULT 0 COMMENT '排序顺序',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_chapter (chapter_id),
    FOREIGN KEY (chapter_id) REFERENCES chapter(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课时表';
```

### 选课表 (enrollment)

```sql
CREATE TABLE enrollment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL COMMENT '学生ID',
    course_id BIGINT NOT NULL COMMENT '课程ID',
    enroll_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '选课时间',
    UNIQUE KEY uk_student_course (student_id, course_id),
    INDEX idx_student (student_id),
    INDEX idx_course (course_id),
    FOREIGN KEY (student_id) REFERENCES user(id),
    FOREIGN KEY (course_id) REFERENCES course(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='选课表';
```

### 学习进度表 (learning_progress)

```sql
CREATE TABLE learning_progress (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL COMMENT '学生ID',
    lesson_id BIGINT NOT NULL COMMENT '课时ID',
    is_completed TINYINT DEFAULT 0 COMMENT '是否完成：1-是，0-否',
    complete_time DATETIME COMMENT '完成时间',
    UNIQUE KEY uk_student_lesson (student_id, lesson_id),
    INDEX idx_student (student_id),
    INDEX idx_lesson (lesson_id),
    FOREIGN KEY (student_id) REFERENCES user(id),
    FOREIGN KEY (lesson_id) REFERENCES lesson(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学习进度表';
```

### 作业表 (assignment)

```sql
CREATE TABLE assignment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    course_id BIGINT NOT NULL COMMENT '课程ID',
    title VARCHAR(100) NOT NULL COMMENT '作业标题',
    content TEXT COMMENT '作业内容',
    deadline DATETIME COMMENT '截止时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_course (course_id),
    FOREIGN KEY (course_id) REFERENCES course(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='作业表';
```

### 作业提交表 (submission)

```sql
CREATE TABLE submission (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    assignment_id BIGINT NOT NULL COMMENT '作业ID',
    student_id BIGINT NOT NULL COMMENT '学生ID',
    content TEXT COMMENT '提交内容',
    attachment VARCHAR(255) COMMENT '附件路径',
    submit_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '提交时间',
    score INT COMMENT '得分',
    feedback TEXT COMMENT '教师反馈',
    grade_time DATETIME COMMENT '批改时间',
    is_late TINYINT DEFAULT 0 COMMENT '是否逾期：1-是，0-否',
    UNIQUE KEY uk_assignment_student (assignment_id, student_id),
    INDEX idx_assignment (assignment_id),
    INDEX idx_student (student_id),
    FOREIGN KEY (assignment_id) REFERENCES assignment(id),
    FOREIGN KEY (student_id) REFERENCES user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='作业提交表';
```

### 测验表 (exam)

```sql
CREATE TABLE exam (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    course_id BIGINT NOT NULL COMMENT '课程ID',
    title VARCHAR(100) NOT NULL COMMENT '测验标题',
    duration INT COMMENT '时长（分钟）',
    total_score INT DEFAULT 100 COMMENT '总分',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_course (course_id),
    FOREIGN KEY (course_id) REFERENCES course(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='测验表';
```

### 题目表 (question)

```sql
CREATE TABLE question (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    exam_id BIGINT NOT NULL COMMENT '测验ID',
    type ENUM('SINGLE', 'MULTIPLE', 'JUDGE') NOT NULL COMMENT '题型',
    content TEXT NOT NULL COMMENT '题干',
    options JSON COMMENT '选项（JSON数组）',
    answer VARCHAR(50) NOT NULL COMMENT '正确答案',
    score INT NOT NULL COMMENT '分值',
    sort_order INT DEFAULT 0 COMMENT '排序',
    INDEX idx_exam (exam_id),
    FOREIGN KEY (exam_id) REFERENCES exam(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='题目表';
```

### 答题记录表 (exam_record)

```sql
CREATE TABLE exam_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    exam_id BIGINT NOT NULL COMMENT '测验ID',
    student_id BIGINT NOT NULL COMMENT '学生ID',
    answers JSON COMMENT '答案（JSON对象）',
    score INT COMMENT '得分',
    start_time DATETIME COMMENT '开始时间',
    submit_time DATETIME COMMENT '提交时间',
    UNIQUE KEY uk_exam_student (exam_id, student_id),
    INDEX idx_exam (exam_id),
    INDEX idx_student (student_id),
    FOREIGN KEY (exam_id) REFERENCES exam(id),
    FOREIGN KEY (student_id) REFERENCES user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='答题记录表';
```

### 评论表 (comment)

```sql
CREATE TABLE comment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    course_id BIGINT NOT NULL COMMENT '课程ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    content TEXT NOT NULL COMMENT '评论内容',
    rating INT COMMENT '评分（1-5）',
    parent_id BIGINT COMMENT '父评论ID（回复）',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_course (course_id),
    INDEX idx_user (user_id),
    INDEX idx_parent (parent_id),
    FOREIGN KEY (course_id) REFERENCES course(id),
    FOREIGN KEY (user_id) REFERENCES user(id),
    FOREIGN KEY (parent_id) REFERENCES comment(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评论表';
```

### 公告表 (announcement)

```sql
CREATE TABLE announcement (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    course_id BIGINT NOT NULL COMMENT '课程ID',
    title VARCHAR(100) NOT NULL COMMENT '公告标题',
    content TEXT NOT NULL COMMENT '公告内容',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_course (course_id),
    FOREIGN KEY (course_id) REFERENCES course(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';
```

## 错误处理

### 统一异常处理

使用 `@ControllerAdvice` 和 `@ExceptionHandler` 实现全局异常处理：

```java
@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException e) {
        // 业务异常处理
    }
    
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleAuthException(AuthenticationException e) {
        // 认证异常处理
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception e) {
        // 通用异常处理
    }
}
```

### 统一响应格式

```json
{
    "code": 200,
    "message": "success",
    "data": {}
}
```

错误响应：
```json
{
    "code": 400,
    "message": "参数验证失败",
    "errors": ["用户名不能为空"]
}
```

### 常见错误码

- 200: 成功
- 400: 请求参数错误
- 401: 未认证
- 403: 无权限
- 404: 资源不存在
- 500: 服务器内部错误

## 测试策略

### 单元测试

- 使用 JUnit 5 和 Mockito 进行单元测试
- 测试覆盖 Service 层的核心业务逻辑
- 重点测试：用户认证、权限验证、数据验证、业务规则

### 集成测试

- 使用 SpringBootTest 进行集成测试
- 测试 Controller 层的接口
- 使用 H2 内存数据库或 TestContainers
- 重点测试：API 接口、数据库操作、事务管理

### 前端测试

- 使用 Vitest 进行单元测试
- 测试组件的渲染和交互逻辑
- 使用 Cypress 进行 E2E 测试
- 重点测试：用户登录流程、课程浏览、视频播放、作业提交

## 安全考虑

### 认证与授权

- 使用 JWT 进行无状态认证
- Token 有效期设置为 24 小时
- 使用 Spring Security 进行权限控制
- 基于角色的访问控制（RBAC）

### 数据安全

- 密码使用 BCrypt 加密存储
- 敏感信息不在日志中输出
- SQL 注入防护（使用 MyBatis 参数化查询）
- XSS 防护（前端输入过滤和转义）

### 文件安全

- 文件类型白名单验证
- 文件大小限制
- 文件名随机化，防止路径遍历
- 视频文件防盗链（可选）

## 性能优化

### 缓存策略

- 使用 Redis 缓存热点数据：
  - 课程列表（5分钟）
  - 课程详情（10分钟）
  - 用户信息（30分钟）
- 使用 Spring Cache 注解简化缓存操作

### 数据库优化

- 合理使用索引
- 分页查询避免全表扫描
- 使用连接池（HikariCP）
- 慢查询日志监控

### 前端优化

- 路由懒加载
- 图片懒加载
- 视频分片加载
- 使用 CDN 加速静态资源

## 部署方案

### 开发环境

- 前端：`npm run dev` 启动开发服务器
- 后端：IDE 直接运行 SpringBoot 主类
- 数据库：本地 MySQL 和 Redis

### 生产环境

```
┌─────────────┐
│   Nginx     │  反向代理 + 静态资源
└──────┬──────┘
       │
┌──────▼──────┐
│  SpringBoot │  应用服务器（可多实例）
└──────┬──────┘
       │
┌──────▼──────┬──────────┬──────────┐
│   MySQL     │  Redis   │  文件存储 │
└─────────────┴──────────┴──────────┘
```

### Docker 部署（可选）

- 使用 Docker Compose 编排多容器
- 前端构建为静态文件，由 Nginx 提供服务
- 后端打包为 JAR，使用 OpenJDK 镜像运行
- 数据库和 Redis 使用官方镜像

## 项目结构

### 后端项目结构

```
online-education-platform/
├── src/main/java/com/education/
│   ├── config/              # 配置类
│   │   ├── SecurityConfig.java
│   │   ├── RedisConfig.java
│   │   └── WebMvcConfig.java
│   ├── controller/          # 控制器
│   │   ├── AuthController.java
│   │   ├── UserController.java
│   │   ├── CourseController.java
│   │   └── ...
│   ├── service/             # 业务逻辑
│   │   ├── UserService.java
│   │   ├── CourseService.java
│   │   └── ...
│   ├── mapper/              # 数据访问
│   │   ├── UserMapper.java
│   │   ├── CourseMapper.java
│   │   └── ...
│   ├── entity/              # 实体类
│   │   ├── User.java
│   │   ├── Course.java
│   │   └── ...
│   ├── dto/                 # 数据传输对象
│   │   ├── LoginRequest.java
│   │   ├── CourseDTO.java
│   │   └── ...
│   ├── vo/                  # 视图对象
│   │   ├── CourseVO.java
│   │   └── ...
│   ├── security/            # 安全相关
│   │   ├── JwtTokenProvider.java
│   │   ├── JwtAuthenticationFilter.java
│   │   └── UserDetailsServiceImpl.java
│   ├── exception/           # 异常处理
│   │   ├── BusinessException.java
│   │   └── GlobalExceptionHandler.java
│   └── util/                # 工具类
│       ├── FileUtil.java
│       └── ResponseUtil.java
├── src/main/resources/
│   ├── mapper/              # MyBatis XML
│   ├── application.yml      # 配置文件
│   └── application-dev.yml  # 开发环境配置
└── pom.xml
```

### 前端项目结构

```
education-frontend/
├── src/
│   ├── api/                 # API 接口
│   │   ├── auth.js
│   │   ├── course.js
│   │   └── ...
│   ├── assets/              # 静态资源
│   ├── components/          # 公共组件
│   │   ├── Header.vue
│   │   ├── VideoPlayer.vue
│   │   └── ...
│   ├── views/               # 页面组件
│   │   ├── Login.vue
│   │   ├── CourseList.vue
│   │   ├── CourseDetail.vue
│   │   └── ...
│   ├── router/              # 路由配置
│   │   └── index.js
│   ├── store/               # 状态管理
│   │   ├── modules/
│   │   │   ├── user.js
│   │   │   └── course.js
│   │   └── index.js
│   ├── utils/               # 工具函数
│   │   ├── request.js       # Axios 封装
│   │   └── auth.js          # Token 管理
│   ├── App.vue
│   └── main.js
├── public/
├── package.json
└── vite.config.js
```
