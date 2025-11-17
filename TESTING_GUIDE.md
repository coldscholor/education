# 在线教育平台 - 测试与运行指南

## 📋 前置准备检查清单

### 1. 环境要求

- [ ] JDK 1.8 或更高版本
- [ ] Maven 3.6+
- [ ] MySQL 8.0+
- [ ] Redis 5.0+
- [ ] Node.js 16+ 和 npm

### 2. 检查环境

```bash
# 检查 Java 版本
java -version

# 检查 Maven 版本
mvn -version

# 检查 MySQL 是否运行
mysql --version

# 检查 Redis 是否运行
redis-cli ping
# 应该返回 PONG

# 检查 Node.js 版本
node -version
npm -version
```

## 🗄️ 数据库准备

### 步骤 1: 创建数据库

```bash
# 登录 MySQL
mysql -u root -p

# 创建数据库
CREATE DATABASE education_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

# 查看数据库
SHOW DATABASES;

# 退出
exit;
```

### 步骤 2: 执行初始化脚本

```bash
# 方式1：使用命令行
mysql -u root -p education_platform < backend/src/main/resources/sql/schema.sql

# 方式2：在 MySQL 客户端中执行
mysql -u root -p
USE education_platform;
SOURCE backend/src/main/resources/sql/schema.sql;
```

### 步骤 3: 验证表创建

```sql
USE education_platform;

-- 查看所有表
SHOW TABLES;

-- 应该看到以下表：
-- announcement
-- assignment
-- chapter
-- comment
-- course
-- enrollment
-- exam
-- exam_record
-- learning_progress
-- lesson
-- question
-- submission
-- user

-- 查看表结构（示例）
DESC user;
DESC course;
```

### 步骤 4: 插入测试数据（可选）

```sql
-- 插入管理员账号（密码：admin123）
INSERT INTO user (username, password, nickname, email, role, status) 
VALUES ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '管理员', 'admin@example.com', 'ADMIN', 1);

-- 插入教师账号（密码：teacher123）
INSERT INTO user (username, password, nickname, email, role, status) 
VALUES ('teacher', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '张老师', 'teacher@example.com', 'TEACHER', 1);

-- 插入学生账号（密码：student123）
INSERT INTO user (username, password, nickname, email, role, status) 
VALUES ('student', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '小明', 'student@example.com', 'STUDENT', 1);
```

## 🔧 后端配置

### 步骤 1: 修改配置文件

编辑 `backend/src/main/resources/application-dev.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/education_platform?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root          # 修改为你的MySQL用户名
    password: your_password # 修改为你的MySQL密码
  
  redis:
    host: localhost
    port: 6379
    password:              # 如果Redis有密码，在这里填写
```

### 步骤 2: 创建上传目录

```bash
# 在项目根目录创建上传文件夹
mkdir -p backend/uploads/images
mkdir -p backend/uploads/videos
mkdir -p backend/uploads/documents
```

## 🧪 后端测试

### 方式 1: 使用 Maven 命令

```bash
cd backend

# 清理并编译
mvn clean compile

# 运行测试（如果有）
mvn test

# 启动应用
mvn spring-boot:run
```

### 方式 2: 使用 IDE（推荐）

1. 用 IntelliJ IDEA 或 Eclipse 打开 `backend` 项目
2. 等待 Maven 依赖下载完成
3. 找到 `EducationPlatformApplication.java`
4. 右键 -> Run 'EducationPlatformApplication'

### 验证后端启动成功

看到以下日志表示启动成功：

```
Started EducationPlatformApplication in X.XXX seconds
```

访问测试：
```bash
# 测试健康检查（如果有）
curl http://localhost:8080/

# 应该返回 404 或其他响应（说明服务已启动）
```

## 🧪 API 接口测试

### 使用 curl 测试

#### 1. 测试注册接口

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "test123456",
    "email": "test@example.com",
    "nickname": "测试用户",
    "role": "STUDENT"
  }'
```

预期响应：
```json
{
  "code": 200,
  "message": "注册成功",
  "data": null
}
```

#### 2. 测试登录接口

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "test123456"
  }'
```

预期响应：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "username": "testuser",
    "role": "STUDENT",
    "nickname": "测试用户"
  }
}
```

#### 3. 测试需要认证的接口

```bash
# 使用上一步获取的 token
TOKEN="your_token_here"

curl -X GET http://localhost:8080/api/auth/info \
  -H "Authorization: Bearer $TOKEN"
```

#### 4. 测试课程列表接口

```bash
curl -X GET "http://localhost:8080/api/courses?pageNum=1&pageSize=10"
```

### 使用 Postman 测试（推荐）

1. 下载并安装 Postman
2. 导入以下环境变量：
   - `base_url`: http://localhost:8080
   - `token`: (登录后获取)

3. 创建测试集合：

**集合 1: 认证测试**
- POST {{base_url}}/api/auth/register
- POST {{base_url}}/api/auth/login
- GET {{base_url}}/api/auth/info (需要 token)

**集合 2: 课程测试**
- GET {{base_url}}/api/courses
- GET {{base_url}}/api/courses/1
- POST {{base_url}}/api/courses (教师权限)

**集合 3: 选课测试**
- POST {{base_url}}/api/enrollments/1 (学生权限)
- GET {{base_url}}/api/enrollments/my-courses (学生权限)

## 🎨 前端测试

### 步骤 1: 安装依赖

```bash
cd frontend

# 安装依赖
npm install

# 如果遇到网络问题，可以使用淘宝镜像
npm install --registry=https://registry.npmmirror.com
```

### 步骤 2: 启动开发服务器

```bash
npm run dev
```

看到以下输出表示启动成功：
```
VITE v4.4.9  ready in XXX ms

➜  Local:   http://localhost:3000/
➜  Network: use --host to expose
```

### 步骤 3: 浏览器测试

1. 打开浏览器访问：http://localhost:3000

2. 测试流程：

**a. 注册测试**
- 点击"注册"按钮
- 填写注册信息
- 提交注册
- 验证是否跳转到登录页

**b. 登录测试**
- 使用注册的账号登录
- 验证是否跳转到首页
- 检查顶部是否显示用户信息

**c. 课程浏览测试**
- 点击"课程"菜单
- 查看课程列表
- 测试搜索功能
- 测试分类筛选

**d. 课程详情测试**
- 点击某个课程
- 查看课程详情
- 测试选课按钮（学生角色）

**e. 我的课程测试**
- 登录学生账号
- 点击"我的课程"
- 查看已选课程列表

## 🐛 常见问题排查

### 问题 1: 后端启动失败

**症状**: 端口被占用
```
Port 8080 was already in use
```

**解决方案**:
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

### 问题 2: 数据库连接失败

**症状**: 
```
Could not connect to database
```

**检查清单**:
- [ ] MySQL 服务是否启动
- [ ] 数据库名称是否正确
- [ ] 用户名密码是否正确
- [ ] 端口号是否正确（默认3306）

### 问题 3: Redis 连接失败

**症状**:
```
Could not connect to Redis
```

**解决方案**:
```bash
# 启动 Redis
redis-server

# 或者在配置文件中注释掉 Redis 相关配置（临时方案）
```

### 问题 4: 前端无法访问后端

**症状**: 
```
Network Error
```

**检查清单**:
- [ ] 后端是否启动（http://localhost:8080）
- [ ] 前端代理配置是否正确（vite.config.js）
- [ ] 浏览器控制台是否有 CORS 错误

### 问题 5: JWT Token 无效

**症状**:
```
401 Unauthorized
```

**解决方案**:
- 检查 Token 是否过期（24小时）
- 重新登录获取新 Token
- 检查请求头格式：`Authorization: Bearer <token>`

## ✅ 测试检查清单

### 后端测试
- [ ] 项目成功编译
- [ ] 应用成功启动
- [ ] 数据库连接正常
- [ ] Redis 连接正常（如果使用）
- [ ] 注册接口正常
- [ ] 登录接口正常
- [ ] JWT Token 生成正常
- [ ] 权限控制正常
- [ ] 文件上传正常

### 前端测试
- [ ] 依赖安装成功
- [ ] 开发服务器启动成功
- [ ] 页面正常显示
- [ ] 路由跳转正常
- [ ] API 请求正常
- [ ] 登录功能正常
- [ ] 注册功能正常
- [ ] 课程列表显示正常

## 📊 性能测试（可选）

### 使用 JMeter 进行压力测试

1. 下载 Apache JMeter
2. 创建测试计划
3. 添加线程组（模拟用户）
4. 添加 HTTP 请求
5. 运行测试并查看结果

### 简单的并发测试

```bash
# 使用 ab (Apache Bench)
ab -n 1000 -c 10 http://localhost:8080/api/courses

# -n: 总请求数
# -c: 并发数
```

## 📝 测试报告模板

```
测试日期：2024-XX-XX
测试人员：XXX
测试环境：开发环境

一、功能测试
1. 用户注册登录：✅ 通过
2. 课程管理：✅ 通过
3. 选课功能：✅ 通过
4. 文件上传：✅ 通过

二、性能测试
1. 响应时间：平均 XXms
2. 并发支持：XX 用户

三、问题记录
1. 问题描述
2. 重现步骤
3. 解决方案

四、测试结论
项目基本功能正常，可以进入下一阶段。
```

## 🎯 下一步

测试通过后，可以：
1. 继续完善前端页面
2. 添加更多功能
3. 优化用户体验
4. 准备部署上线
