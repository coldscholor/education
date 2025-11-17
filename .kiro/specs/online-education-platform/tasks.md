# 在线教育平台实施任务清单

## 后端开发任务

- [x] 1. 搭建 SpringBoot 项目基础架构


  - 创建 Maven 项目，配置 pom.xml 依赖（SpringBoot、MyBatis Plus、MySQL、Redis、JWT 等）
  - 创建项目目录结构（controller、service、mapper、entity、dto、vo、config、security、exception、util）
  - 配置 application.yml（数据库连接、Redis 配置、文件上传路径、JWT 密钥等）
  - 编写统一响应类 Result 和全局异常处理器 GlobalExceptionHandler
  - _需求: 所有需求的基础_

- [x] 2. 实现数据库设计与初始化


  - 编写数据库初始化 SQL 脚本，创建 12 张核心表（user、course、chapter、lesson、enrollment、learning_progress、assignment、submission、exam、question、exam_record、comment、announcement）
  - 为每张表添加必要的索引和外键约束
  - 创建对应的 Entity 实体类，使用 MyBatis Plus 注解
  - _需求: 所有需求的基础_

- [x] 3. 实现用户认证与授权模块


  - [x] 3.1 实现 JWT 工具类和 Spring Security 配置


    - 编写 JwtTokenProvider 类，实现 JWT 生成、解析、验证功能
    - 编写 JwtAuthenticationFilter 拦截器，验证请求中的 Token
    - 配置 SecurityConfig，设置接口权限规则和跨域配置
    - 实现 UserDetailsServiceImpl，加载用户信息和权限
    - _需求: 1.2, 1.3_
  
  - [x] 3.2 实现用户注册和登录接口


    - 编写 AuthController，实现注册、登录、登出接口
    - 实现 UserService 的注册逻辑：验证用户名唯一性、邮箱格式、密码强度，使用 BCrypt 加密密码
    - 实现登录逻辑：验证用户名密码，生成并返回 JWT Token
    - 编写 DTO 类：RegisterRequest、LoginRequest、LoginResponse
    - _需求: 1.1, 1.2, 1.4_

- [x] 4. 实现用户管理模块

  - [x] 4.1 实现用户个人信息管理接口


    - 编写 UserController，实现获取个人信息、更新个人信息、修改密码接口
    - 实现 UserService 的更新逻辑：验证数据格式，更新用户记录
    - 实现密码修改逻辑：验证原密码，加密新密码后更新
    - 编写 DTO 和 VO 类：UserProfileVO、UpdateProfileRequest、ChangePasswordRequest
    - _需求: 2.1, 2.2, 2.4_
  
  - [x] 4.2 实现头像上传功能


    - 编写 FileController 的头像上传接口
    - 实现 FileService：验证文件类型（JPG、PNG、GIF）和大小（5MB），保存文件到服务器
    - 生成随机文件名，返回文件访问路径
    - 更新用户表的头像字段
    - _需求: 2.3, 12.2, 12.4_

- [x] 5. 实现课程管理模块


  - [x] 5.1 实现课程 CRUD 接口


    - 编写 CourseController，实现创建、更新、删除、查询课程接口
    - 实现 CourseService：保存课程信息，验证教师权限，软删除课程
    - 编写 CourseMapper 的 SQL 查询，支持分页、搜索、分类筛选
    - 编写 DTO 和 VO 类：CourseCreateRequest、CourseUpdateRequest、CourseVO、CourseDetailVO
    - _需求: 3.1, 3.2, 3.3, 4.1, 4.2, 4.3_
  
  - [x] 5.2 实现章节和课时管理接口


    - 编写 ChapterController 和 LessonController
    - 实现 ChapterService：添加、更新、删除章节，保存排序顺序
    - 实现 LessonService：添加、更新、删除课时，保存视频路径和时长
    - 验证教师对课程的权限
    - 编写 DTO 和 VO 类：ChapterRequest、LessonRequest、ChapterVO、LessonVO
    - _需求: 3.4, 3.5_
  
  - [x] 5.3 实现课程详情查询接口


    - 实现 CourseService 的详情查询：返回课程信息、章节列表、课时列表、选课人数
    - 查询当前用户是否已选修该课程
    - 计算课程平均评分（从评论表）
    - _需求: 4.4, 4.5_

- [x] 6. 实现选课与学习进度模块

  - [x] 6.1 实现选课和退课接口


    - 编写 EnrollmentController，实现选课、退课、查询我的课程接口
    - 实现 EnrollmentService：验证重复选课，创建选课记录，更新课程选课人数
    - 实现退课逻辑：删除选课记录，减少选课人数
    - 编写 VO 类：MyCourseVO
    - _需求: 5.1, 5.2, 5.3, 5.4_
  
  - [x] 6.2 实现学习进度跟踪接口


    - 编写 LearningProgressController，实现标记课时完成、查询学习进度接口
    - 实现 LearningProgressService：记录课时完成状态和时间
    - 计算课程学习进度百分比：已完成课时数 / 总课时数
    - 在课程详情中显示每个课时的完成状态
    - _需求: 6.2, 6.3, 6.4_
  
  - [x] 6.3 实现视频播放接口


    - 编写接口返回视频文件访问路径
    - 配置静态资源映射或使用文件流返回
    - _需求: 6.1_

- [x] 7. 实现作业管理模块

  - [x] 7.1 实现作业发布和查询接口



    - 编写 AssignmentController，实现发布作业、查询作业列表、查询作业详情接口
    - 实现 AssignmentService：保存作业信息（标题、内容、截止时间），关联课程
    - 查询作业列表时，标注学生的提交状态和批改状态
    - 编写 DTO 和 VO 类：AssignmentCreateRequest、AssignmentVO、AssignmentDetailVO
    - _需求: 7.1, 7.4_
  
  - [x] 7.2 实现作业提交接口

    - 编写 SubmissionController，实现提交作业接口
    - 实现 SubmissionService：保存提交内容和时间，判断是否逾期
    - 支持上传附件文件
    - 编写 DTO 类：SubmissionRequest
    - _需求: 7.2, 7.5_
  
  - [x] 7.3 实现作业批改接口

    - 编写接口供教师批改作业
    - 实现批改逻辑：保存评分和评语，更新批改状态和时间
    - 验证教师权限
    - 编写 DTO 类：GradeRequest
    - _需求: 7.3_

- [ ] 8. 实现在线测验模块
  - [ ] 8.1 实现测验创建和题目管理接口
    - 编写 ExamController，实现创建测验、添加题目接口
    - 实现 ExamService：保存测验信息（标题、时长、总分）
    - 实现 QuestionService：保存题目信息（类型、题干、选项、答案、分值）
    - 编写 DTO 类：ExamCreateRequest、QuestionCreateRequest
    - _需求: 8.1, 8.2_
  
  - [ ] 8.2 实现测验答题接口
    - 编写接口供学生开始测验和提交答案
    - 实现 ExamRecordService：记录开始时间，返回题目（不含答案）
    - 实现提交逻辑：计算得分，保存答题记录，返回结果
    - 验证测验时长，超时自动提交
    - 编写 DTO 和 VO 类：ExamStartResponse、ExamSubmitRequest、ExamResultVO
    - _需求: 8.3, 8.4, 8.5_

- [x] 9. 实现评论互动模块


  - 编写 CommentController，实现发表评论、查询评论列表、回复评论、删除评论接口
  - 实现 CommentService：保存评论内容、评分、发表时间，关联课程和用户
  - 实现回复功能：保存 parent_id 关联父评论
  - 查询评论列表时按时间倒序排列，支持分页
  - 验证删除权限（只能删除自己的评论）
  - 编写 DTO 和 VO 类：CommentCreateRequest、CommentVO
  - _需求: 9.1, 9.2, 9.3, 9.4_

- [x] 10. 实现公告管理模块


  - 编写 AnnouncementController，实现发布、查询、更新、删除公告接口
  - 实现 AnnouncementService：保存公告信息，关联课程
  - 验证教师权限（只能操作自己课程的公告）
  - 查询公告列表时按时间倒序排列
  - 编写 DTO 和 VO 类：AnnouncementCreateRequest、AnnouncementVO
  - _需求: 10.1, 10.2, 10.3, 10.4_

- [x] 11. 实现管理员功能模块

  - [x] 11.1 实现用户管理接口


    - 编写 AdminController 的用户管理接口：查询用户列表、禁用/启用用户
    - 实现 AdminService：支持按角色、状态筛选用户
    - 实现禁用逻辑：更新用户状态，阻止登录
    - 添加 @PreAuthorize("hasRole('ADMIN')") 权限验证
    - _需求: 11.1, 11.2_
  
  - [x] 11.2 实现课程管理和统计接口

    - 实现管理员查询所有课程接口（包括已删除）
    - 实现管理员删除课程接口（级联删除相关数据）
    - 实现平台统计接口：查询用户总数、课程总数、选课总数
    - _需求: 11.3, 11.4, 11.5_

- [x] 12. 实现文件上传模块

  - 编写 FileController，实现上传图片、视频、文档接口
  - 实现 FileService：验证文件类型和大小，保存文件到服务器
  - 图片限制：JPG、PNG、GIF，5MB
  - 视频限制：MP4、AVI、MOV，500MB
  - 生成随机文件名，返回访问路径
  - 配置静态资源映射
  - _需求: 12.1, 12.2, 12.3, 12.4_

- [x] 13. 实现 Redis 缓存优化



  - 配置 RedisTemplate 和缓存管理器
  - 为热点数据添加缓存：课程列表（5分钟）、课程详情（10分钟）、用户信息（30分钟）
  - 使用 @Cacheable、@CacheEvict 注解
  - 实现缓存更新策略：数据修改时清除相关缓存
  - _需求: 性能优化_

- [ ]* 14. 编写后端单元测试
  - 使用 JUnit 5 和 Mockito 编写 Service 层单元测试
  - 测试核心业务逻辑：用户注册登录、权限验证、课程管理、选课逻辑
  - 使用 SpringBootTest 编写 Controller 层集成测试
  - 使用 H2 内存数据库进行测试
  - _需求: 测试策略_

## 前端开发任务

- [x] 15. 搭建 Vue 项目基础架构



  - 使用 Vite 创建 Vue 3 项目
  - 安装依赖：Vue Router、Pinia、Axios、Element Plus、Video.js
  - 创建项目目录结构（api、assets、components、views、router、store、utils）
  - 配置 Axios 拦截器：请求添加 Token，响应统一错误处理
  - 配置路由守卫：验证登录状态
  - _需求: 所有需求的基础_

- [ ] 16. 实现用户认证页面
  - [ ] 16.1 实现登录和注册页面
    - 创建 Login.vue 和 Register.vue 组件
    - 实现登录表单：用户名、密码输入，表单验证
    - 实现注册表单：用户名、邮箱、密码、角色选择，表单验证
    - 调用登录/注册 API，保存 Token 到 localStorage
    - 登录成功后跳转到首页
    - _需求: 1.1, 1.2, 1.4_
  
  - [ ] 16.2 实现用户状态管理
    - 创建 Pinia store 的 user 模块
    - 实现 login、logout、getUserInfo actions
    - 保存用户信息和 Token 到 state
    - 实现路由守卫：未登录跳转到登录页
    - _需求: 1.2, 1.3_

- [ ] 17. 实现用户个人中心页面
  - 创建 Profile.vue 组件
  - 实现个人信息展示和编辑表单
  - 实现头像上传功能：选择文件、预览、上传
  - 实现修改密码功能：原密码、新密码输入，表单验证
  - 调用相关 API 更新用户信息
  - _需求: 2.1, 2.2, 2.3, 2.4_

- [ ] 18. 实现课程列表和搜索页面
  - 创建 CourseList.vue 组件
  - 实现课程卡片展示：封面、标题、简介、教师、选课人数
  - 实现搜索功能：关键词输入框，实时搜索
  - 实现分类筛选：分类下拉选择
  - 实现分页加载
  - 调用课程列表 API
  - _需求: 4.1, 4.2, 4.3_

- [ ] 19. 实现课程详情页面
  - [ ] 19.1 实现课程信息展示
    - 创建 CourseDetail.vue 组件
    - 展示课程完整信息：封面、标题、简介、教师、选课人数、评分
    - 展示章节和课时列表：树形结构或折叠面板
    - 显示选课状态和选课按钮
    - 调用课程详情 API
    - _需求: 4.4, 4.5_
  
  - [ ] 19.2 实现选课和退课功能
    - 实现选课按钮点击事件，调用选课 API
    - 实现退课按钮，调用退课 API
    - 更新选课状态和选课人数
    - _需求: 5.1, 5.2_

- [ ] 20. 实现我的课程页面
  - 创建 MyCourses.vue 组件
  - 展示已选课程列表：课程卡片，显示学习进度
  - 点击课程进入学习页面
  - 调用我的课程 API
  - _需求: 5.3_

- [ ] 21. 实现课程学习页面
  - [ ] 21.1 实现视频播放功能
    - 创建 CourseLearn.vue 组件
    - 集成 Video.js 播放器，播放课时视频
    - 左侧显示章节课时列表，右侧显示视频播放器
    - 点击课时切换视频
    - 显示课时完成状态（已完成/未完成）
    - _需求: 6.1, 6.4_
  
  - [ ] 21.2 实现学习进度记录
    - 视频播放完成后，调用标记完成 API
    - 更新课时完成状态
    - 显示课程整体学习进度百分比
    - _需求: 6.2, 6.3_

- [ ] 22. 实现作业功能页面
  - [ ] 22.1 实现作业列表和详情页面
    - 创建 AssignmentList.vue 组件，展示课程作业列表
    - 显示作业标题、截止时间、提交状态、批改状态
    - 创建 AssignmentDetail.vue 组件，展示作业详情
    - _需求: 7.4_
  
  - [ ] 22.2 实现作业提交功能
    - 实现作业提交表单：内容输入、附件上传
    - 调用提交作业 API
    - 显示提交成功提示和逾期提示
    - _需求: 7.2, 7.5_

- [ ] 23. 实现测验功能页面
  - [ ] 23.1 实现测验答题页面
    - 创建 ExamTake.vue 组件
    - 展示题目列表：单选、多选、判断题
    - 实现答题选择和提交
    - 显示倒计时，时间到自动提交
    - 调用开始测验和提交答案 API
    - _需求: 8.3, 8.4, 8.5_
  
  - [ ] 23.2 实现测验结果页面
    - 创建 ExamResult.vue 组件
    - 展示测验得分、正确率、答题详情
    - _需求: 8.4_

- [ ] 24. 实现评论功能组件
  - 创建 CommentSection.vue 组件
  - 展示评论列表：用户头像、昵称、评分、内容、时间
  - 实现发表评论功能：内容输入、评分选择
  - 实现回复评论功能：回复输入框
  - 实现删除评论功能（自己的评论）
  - 在课程详情页集成评论组件
  - _需求: 9.1, 9.2, 9.3, 9.4_

- [ ] 25. 实现公告功能页面
  - 创建 AnnouncementList.vue 组件
  - 在课程详情页或学习页展示公告列表
  - 展示公告标题、内容、发布时间
  - 按时间倒序排列
  - _需求: 10.2_

- [ ] 26. 实现教师课程管理页面
  - [ ] 26.1 实现教师课程列表页面
    - 创建 TeacherCourses.vue 组件
    - 展示教师创建的课程列表
    - 提供创建、编辑、删除课程按钮
    - _需求: 3.1, 3.2, 3.3_
  
  - [ ] 26.2 实现课程编辑页面
    - 创建 CourseEdit.vue 组件
    - 实现课程信息编辑表单：标题、简介、分类、封面上传
    - 实现章节管理：添加、编辑、删除、排序
    - 实现课时管理：添加、编辑、删除、视频上传
    - 调用相关 API
    - _需求: 3.1, 3.2, 3.4, 3.5_

- [ ] 27. 实现教师作业管理页面
  - 创建 TeacherAssignments.vue 组件
  - 实现发布作业功能：标题、内容、截止时间输入
  - 展示作业提交列表：学生姓名、提交时间、批改状态
  - 实现批改作业功能：评分、评语输入
  - 调用相关 API
  - _需求: 7.1, 7.3_

- [ ] 28. 实现教师测验管理页面
  - 创建 TeacherExams.vue 组件
  - 实现创建测验功能：标题、时长、总分输入
  - 实现添加题目功能：题型选择、题干、选项、答案、分值输入
  - 展示测验列表和题目列表
  - 调用相关 API
  - _需求: 8.1, 8.2_

- [ ] 29. 实现教师公告管理页面
  - 创建 TeacherAnnouncements.vue 组件
  - 实现发布公告功能：标题、内容输入
  - 展示公告列表，提供编辑、删除按钮
  - 调用相关 API
  - _需求: 10.1, 10.3, 10.4_

- [ ] 30. 实现管理员后台页面
  - [ ] 30.1 实现用户管理页面
    - 创建 AdminUsers.vue 组件
    - 展示用户列表：用户名、邮箱、角色、状态
    - 实现筛选功能：按角色、状态筛选
    - 实现禁用/启用用户功能
    - _需求: 11.1, 11.2_
  
  - [ ] 30.2 实现课程管理和统计页面
    - 创建 AdminCourses.vue 组件，展示所有课程（包括已删除）
    - 实现删除课程功能
    - 创建 AdminDashboard.vue 组件，展示平台统计数据
    - _需求: 11.3, 11.4, 11.5_

- [ ] 31. 实现通用组件和布局
  - 创建 Header.vue 组件：导航栏，显示用户信息和登出按钮
  - 创建 Footer.vue 组件
  - 创建 Layout.vue 布局组件
  - 创建 VideoPlayer.vue 视频播放器组件
  - 创建 FileUpload.vue 文件上传组件
  - _需求: 所有需求的基础_

- [ ]* 32. 编写前端单元测试
  - 使用 Vitest 编写组件单元测试
  - 测试关键组件的渲染和交互逻辑
  - 使用 Cypress 编写 E2E 测试
  - 测试核心用户流程：登录、选课、视频学习、作业提交
  - _需求: 测试策略_

## 集成与部署任务

- [ ] 33. 前后端联调与测试


  - 配置前端代理，解决跨域问题
  - 测试所有 API 接口的正确性
  - 测试用户权限和角色控制
  - 测试文件上传和视频播放功能
  - 修复发现的 Bug
  - _需求: 所有需求_

- [ ]* 34. 编写项目文档
  - 编写 README.md：项目介绍、技术栈、安装运行说明
  - 编写 API 文档：使用 Swagger 或手动编写
  - 编写数据库设计文档
  - 编写部署文档
  - _需求: 文档需求_

- [ ]* 35. 项目部署
  - 前端打包：npm run build，生成静态文件
  - 配置 Nginx：反向代理后端 API，提供前端静态资源
  - 后端打包：mvn package，生成 JAR 文件
  - 部署到服务器：使用 Java 运行 JAR，或使用 Docker 容器化部署
  - 配置生产环境数据库和 Redis
  - _需求: 部署需求_
