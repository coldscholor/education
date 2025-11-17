# 🚀 快速启动指南

## 📋 准备工作清单

- [x] Java 17 ✅（已安装）
- [x] Maven 3.6+ ✅（已安装）
- [x] Node.js 18+ ✅（已安装）
- [ ] MySQL 8.0+ ❌（需要安装）
- [x] Redis ✅（使用远程服务器）

---

## 第一步：安装 MySQL

### 快速安装（推荐）

1. **下载 MySQL 8.0**
   - 官网：https://dev.mysql.com/downloads/mysql/
   - 选择：`mysql-8.0.xx-winx64.zip`（免安装版）

2. **解压并配置**
   - 解压到：`D:\mysql-8.0.35`
   - 创建 `my.ini` 配置文件（参考 `MYSQL_INSTALLATION_GUIDE.md`）

3. **初始化并启动**
   ```bash
   # 以管理员身份运行 CMD
   cd D:\mysql-8.0.35\bin
   mysqld --initialize --console  # 记住临时密码
   mysqld --install MySQL
   net start MySQL
   ```

4. **修改密码**
   ```bash
   mysql -u root -p  # 输入临时密码
   ALTER USER 'root'@'localhost' IDENTIFIED BY 'root';
   FLUSH PRIVILEGES;
   exit;
   ```

**详细步骤请查看：** `MYSQL_INSTALLATION_GUIDE.md`

---

## 第二步：初始化数据库

### 方法1：使用批处理脚本（最简单）

```bash
# 双击运行
init-database.bat
```

### 方法2：手动执行 SQL

```bash
# 登录 MySQL
mysql -u root -p

# 执行脚本
source D:/java/education/backend/src/main/resources/sql/schema.sql
source D:/java/education/backend/src/main/resources/sql/test-data.sql

# 验证
USE education_platform;
SHOW TABLES;
SELECT * FROM user;
exit;
```

---

## 第三步：配置项目

### 1. 检查数据库配置

文件：`backend/src/main/resources/application-dev.yml`

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/education_platform?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: root  # 改成你的 MySQL 密码
  
  redis:
    host: 120.46.5.5
    port: 6379
    password: 123456
```

### 2. 确认端口配置

- 后端：8081
- 前端：3000
- MySQL：3306
- Redis：6379

---

## 第四步：启动项目

### 1. 启动后端

```bash
cd backend
mvn spring-boot:run
```

等待看到：
```
Started EducationPlatformApplication in X.XXX seconds
```

### 2. 启动前端

**新开一个终端窗口**

```bash
cd frontend
npm run dev
```

或者直接运行：
```bash
cd frontend
start-dev.bat
```

等待看到：
```
VITE v4.5.14  ready in XXX ms
➜  Local:   http://localhost:3000/
```

---

## 第五步：访问系统

### 前端地址
http://localhost:3000

### 测试账号

| 角色 | 用户名 | 密码 | 说明 |
|------|--------|------|------|
| 管理员 | admin | admin123 | 系统管理员 |
| 教师 | teacher1 | teacher123 | 张老师 |
| 学生 | student1 | student123 | 小明 |

---

## 📁 项目文件说明

### SQL 脚本
- `backend/src/main/resources/sql/schema.sql` - 数据库表结构
- `backend/src/main/resources/sql/test-data.sql` - 测试数据

### 初始化脚本
- `init-database.bat` - 自动初始化数据库（Windows）
- `init-all.sql` - 合并的 SQL 脚本

### 启动脚本
- `start-backend.bat` - 启动后端（Windows）
- `start-frontend.bat` - 启动前端（Windows）
- `frontend/start-dev.bat` - 前端开发服务器

### 文档
- `MYSQL_INSTALLATION_GUIDE.md` - MySQL 详细安装指南
- `DATABASE_SETUP.md` - 数据库初始化指南
- `FRONTEND_SETUP_GUIDE.md` - 前端环境搭建指南
- `README.md` - 项目说明
- `QUICK_START.md` - 本文档

---

## ❓ 常见问题

### Q1: 后端启动失败，提示数据库连接错误？
**A:** 
1. 确认 MySQL 已启动：`net start MySQL`
2. 确认数据库已创建：`mysql -u root -p` 然后 `SHOW DATABASES;`
3. 检查用户名密码是否正确

### Q2: 前端访问 localhost:3000 显示空白？
**A:** 
1. 检查前端是否启动成功
2. 打开浏览器控制台（F12）查看错误
3. 确认后端已启动

### Q3: 登录失败？
**A:** 
1. 确认数据库中有测试用户：`SELECT * FROM user;`
2. 检查密码是否正确（见上面的测试账号表）
3. 查看后端日志是否有错误

### Q4: 端口被占用？
**A:** 
- 后端 8081 被占用：修改 `application-dev.yml` 中的 `server.port`
- 前端 3000 被占用：修改 `frontend/vite.config.js` 中的 `server.port`

---

## 🎯 下一步

系统启动成功后，你可以：

1. **浏览课程** - 查看已有的测试课程
2. **注册账号** - 创建新的学生或教师账号
3. **选课学习** - 学生选课并观看视频
4. **发布课程** - 教师创建和管理课程
5. **系统管理** - 管理员管理用户和课程

---

## 📞 需要帮助？

如果遇到问题：
1. 查看对应的详细文档
2. 检查后端日志（终端输出）
3. 检查前端控制台（浏览器 F12）
4. 提供具体的错误信息

祝你使用愉快！🎉
