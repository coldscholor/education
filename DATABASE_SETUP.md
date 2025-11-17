# 数据库初始化指南

## 📋 前提条件

确保 MySQL 已安装并运行（版本 5.7+ 或 8.0+）

---

## 🚀 快速初始化（推荐）

### 方法1：使用 MySQL 命令行

1. **打开命令行，登录 MySQL**
   ```bash
   mysql -u root -p
   ```
   输入你的 MySQL root 密码

2. **执行初始化脚本**
   ```sql
   source D:/java/education/backend/src/main/resources/sql/schema.sql
   source D:/java/education/backend/src/main/resources/sql/test-data.sql
   ```

3. **验证数据库**
   ```sql
   USE education_platform;
   SHOW TABLES;
   SELECT COUNT(*) FROM user;
   ```

4. **退出**
   ```sql
   exit;
   ```

---

### 方法2：使用 MySQL Workbench 或 Navicat

1. 打开 MySQL Workbench 或 Navicat
2. 连接到你的 MySQL 服务器
3. 打开 SQL 文件：
   - `backend/src/main/resources/sql/schema.sql`
   - `backend/src/main/resources/sql/test-data.sql`
4. 依次执行这两个文件

---

### 方法3：一键执行脚本（Windows）

我已经为你创建了一个批处理脚本，直接运行即可：

```bash
init-database.bat
```

**注意：** 需要修改脚本中的 MySQL 密码

---

## 📝 数据库配置信息

创建完成后，确保 `application-dev.yml` 中的配置正确：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/education_platform?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: root  # 改成你的 MySQL 密码
```

---

## 🎯 测试账号

数据库初始化后会自动创建以下测试账号：

| 角色 | 用户名 | 密码 | 说明 |
|------|--------|------|------|
| 管理员 | admin | admin123 | 系统管理员 |
| 教师 | teacher1 | teacher123 | 测试教师账号 |
| 学生 | student1 | student123 | 测试学生账号 |

---

## ❓ 常见问题

### Q1: 提示"Access denied for user"？
**A:** 检查 MySQL 用户名和密码是否正确

### Q2: 提示"Unknown database"？
**A:** 确保先执行了 schema.sql 创建数据库

### Q3: 提示"Table doesn't exist"？
**A:** 确保 schema.sql 执行成功，检查是否有错误信息

### Q4: 如何重置数据库？
**A:** 
```sql
DROP DATABASE education_platform;
-- 然后重新执行初始化脚本
```

---

## 🔍 验证数据库

执行以下 SQL 验证数据是否正确导入：

```sql
USE education_platform;

-- 查看所有表
SHOW TABLES;

-- 查看用户数量
SELECT COUNT(*) as user_count FROM user;

-- 查看课程数量
SELECT COUNT(*) as course_count FROM course;

-- 查看测试账号
SELECT username, role FROM user;
```

预期结果：
- 应该有 12 张表
- 至少有 3 个用户（admin, teacher1, student1）
- 可能有一些测试课程数据

---

## 📞 需要帮助？

如果遇到问题，请提供：
1. MySQL 版本（`SELECT VERSION();`）
2. 具体的错误信息
3. 执行的命令

祝你初始化顺利！🎉
