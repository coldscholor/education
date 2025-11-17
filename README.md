# 在线教育平台

一个完整的前后端分离的在线教育平台，基于 SpringBoot + Vue3 开发。

## 📚 项目简介

这是一个功能完整的在线教育平台，支持课程管理、在线学习、作业提交、互动评论等功能。适合作为毕业设计项目或学习实战项目。

### 主要功能

- 👤 **用户系统**: 注册、登录、权限管理（学生/教师/管理员）
- 📖 **课程管理**: 课程发布、章节课时管理、课程搜索
- 🎓 **在线学习**: 视频播放、学习进度跟踪、选课退课
- 📝 **作业系统**: 作业发布、在线提交、教师批改
- 💬 **互动功能**: 课程评论、评分、公告发布
- 👨‍🏫 **教师功能**: 课程创建、内容管理、作业批改
- 🔧 **管理后台**: 用户管理、课程管理、数据统计

## 🛠️ 技术栈

### 后端
- SpringBoot 2.7.18
- Spring Security + JWT
- MyBatis Plus 3.5.3
- MySQL 8.0
- Redis
- Maven

### 前端
- Vue 3.3
- Vite 4.4
- Vue Router 4.2
- Pinia 2.1
- Element Plus 2.3
- Axios 1.5

## 📁 项目结构

```
online-education-platform/
├── backend/                 # 后端项目（SpringBoot）
│   ├── src/
│   │   ├── main/java/com/education/
│   │   │   ├── controller/  # 控制器
│   │   │   ├── service/     # 业务逻辑
│   │   │   ├── mapper/      # 数据访问
│   │   │   ├── entity/      # 实体类
│   │   │   ├── dto/         # 数据传输对象
│   │   │   ├── vo/          # 视图对象
│   │   │   ├── config/      # 配置类
│   │   │   ├── security/    # 安全相关
│   │   │   └── ...
│   │   └── resources/
│   │       ├── sql/         # 数据库脚本
│   │       └── application.yml
│   └── pom.xml
│
├── frontend/                # 前端项目（Vue3）
│   ├── src/
│   │   ├── api/            # API接口
│   │   ├── views/          # 页面组件
│   │   ├── components/     # 公共组件
│   │   ├── router/         # 路由配置
│   │   ├── store/          # 状态管理
│   │   └── utils/          # 工具函数
│   ├── package.json
│   └── vite.config.js
│
└── docs/                    # 文档
    ├── QUICK_START.md      # 快速启动
    ├── TESTING_GUIDE.md    # 测试指南
    └── API_DOCUMENTATION.md # API文档
```

## 🚀 快速开始

### 前置要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Node.js 16+
- Redis（可选）

### 1. 检查环境

```bash
# 查看详细的环境检查步骤
cat check-environment.md
```

### 2. 准备数据库

```bash
# 创建数据库
mysql -u root -p
CREATE DATABASE education_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

# 导入表结构
USE education_platform;
SOURCE backend/src/main/resources/sql/schema.sql;

# 导入测试数据（可选）
SOURCE backend/src/main/resources/sql/test-data.sql;
```

### 3. 配置后端

编辑 `backend/src/main/resources/application-dev.yml`：

```yaml
spring:
  datasource:
    username: root          # 修改为你的MySQL用户名
    password: your_password # 修改为你的MySQL密码
```

### 4. 启动后端

```bash
cd backend
mvn spring-boot:run
```

访问：http://localhost:8080

### 5. 启动前端

```bash
cd frontend
npm install
npm run dev
```

访问：http://localhost:3000

## 📖 文档

- [快速启动指南](QUICK_START.md) - 5分钟快速启动
- [测试指南](TESTING_GUIDE.md) - 详细的测试步骤
- [环境检查](check-environment.md) - 环境配置检查
- [API文档](backend/API_DOCUMENTATION.md) - 后端API接口文档
- [项目总结](PROJECT_SUMMARY.md) - 完整的项目说明

## 🧪 测试账号

如果导入了测试数据，可以使用以下账号登录：

| 角色 | 用户名 | 密码 | 说明 |
|------|--------|------|------|
| 管理员 | admin | admin123 | 管理后台权限 |
| 教师 | teacher1 | teacher123 | 可以创建课程 |
| 学生 | student1 | student123 | 可以选课学习 |

## 📸 功能截图

### 首页
- 课程展示
- 搜索功能

### 课程管理
- 课程列表
- 课程详情
- 章节课时

### 学习中心
- 我的课程
- 视频播放
- 学习进度

### 教师中心
- 课程管理
- 作业批改

### 管理后台
- 用户管理
- 数据统计

## 🎯 功能特点

### 1. 完整的权限系统
- JWT Token 认证
- 基于角色的访问控制（RBAC）
- 三种角色：学生、教师、管理员

### 2. 课程管理
- 课程CRUD操作
- 章节课时管理
- 课程搜索和分类
- 课程评分和评论

### 3. 学习功能
- 在线视频播放
- 学习进度跟踪
- 选课退课
- 课程收藏

### 4. 作业系统
- 作业发布和提交
- 逾期判断
- 在线批改
- 成绩查询

### 5. 互动功能
- 课程评论
- 评分系统
- 公告发布
- 消息通知

### 6. 管理功能
- 用户管理
- 课程审核
- 数据统计
- 系统配置

## 🔧 开发说明

### 后端开发

```bash
cd backend

# 编译
mvn clean compile

# 运行测试
mvn test

# 打包
mvn clean package

# 运行
java -jar target/online-education-platform-1.0.0.jar
```

### 前端开发

```bash
cd frontend

# 安装依赖
npm install

# 开发模式
npm run dev

# 构建生产版本
npm run build

# 预览生产版本
npm run preview
```

## 📝 API 接口

### 认证接口
- POST /api/auth/register - 用户注册
- POST /api/auth/login - 用户登录
- GET /api/auth/info - 获取用户信息

### 课程接口
- GET /api/courses - 课程列表
- GET /api/courses/{id} - 课程详情
- POST /api/courses - 创建课程（教师）
- PUT /api/courses/{id} - 更新课程（教师）

### 选课接口
- POST /api/enrollments/{courseId} - 选课
- DELETE /api/enrollments/{courseId} - 退课
- GET /api/enrollments/my-courses - 我的课程

更多接口请查看 [API文档](backend/API_DOCUMENTATION.md)

## 🐛 常见问题

### 1. 端口被占用
修改配置文件中的端口号

### 2. 数据库连接失败
检查MySQL服务是否启动，用户名密码是否正确

### 3. Redis连接失败
可以暂时注释掉Redis配置，或安装Redis服务

### 4. 前端无法访问后端
检查后端是否启动，代理配置是否正确

详细问题排查请查看 [测试指南](TESTING_GUIDE.md)

## 📈 性能优化

- Redis 缓存热点数据
- 数据库索引优化
- 分页查询
- 前端路由懒加载
- 图片懒加载

## 🔒 安全特性

- JWT Token 认证
- BCrypt 密码加密
- SQL 注入防护
- XSS 防护
- CSRF 防护
- 文件类型验证

## 🚧 待完善功能

- [ ] 在线测验模块
- [ ] 实时聊天功能
- [ ] 直播课程
- [ ] 证书系统
- [ ] 支付系统
- [ ] 移动端适配

## 📄 许可证

MIT License

## 👥 贡献

欢迎提交 Issue 和 Pull Request

## 📞 联系方式

如有问题，请查看文档或提交 Issue

## 🙏 致谢

感谢所有开源项目的贡献者

---

⭐ 如果这个项目对你有帮助，请给个 Star！
