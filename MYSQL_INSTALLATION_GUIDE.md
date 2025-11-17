# MySQL 安装指南

## 📦 下载 MySQL

### 推荐版本：MySQL 8.0

**官方下载地址：**
- 官网：https://dev.mysql.com/downloads/mysql/
- 国内镜像：https://mirrors.tuna.tsinghua.edu.cn/mysql/downloads/MySQL-8.0/

**Windows 用户推荐下载：**
- `mysql-8.0.xx-winx64.zip`（免安装版，推荐）
- 或 `mysql-installer-community-8.0.xx.msi`（安装版）

---

## 🚀 安装步骤

### 方法1：免安装版（推荐）

#### 1. 解压文件
将下载的 zip 文件解压到你想安装的目录，例如：
```
D:\mysql-8.0.35
```

#### 2. 创建配置文件
在 MySQL 根目录创建 `my.ini` 文件，内容如下：

```ini
[mysqld]
# 设置 MySQL 安装目录
basedir=D:\\mysql-8.0.35
# 设置数据存放目录
datadir=D:\\mysql-8.0.35\\data
# 设置端口
port=3306
# 设置字符集
character-set-server=utf8mb4
collation-server=utf8mb4_unicode_ci
# 允许最大连接数
max_connections=200
# 允许连接失败的次数
max_connect_errors=10

[mysql]
# 设置 mysql 客户端默认字符集
default-character-set=utf8mb4

[client]
# 设置客户端默认字符集
default-character-set=utf8mb4
port=3306
```

**注意：** 将 `basedir` 和 `datadir` 改成你的实际路径！

#### 3. 初始化数据库
以**管理员身份**打开命令提示符（CMD），执行：

```bash
# 进入 MySQL bin 目录
cd D:\mysql-8.0.35\bin

# 初始化数据库（会生成临时密码）
mysqld --initialize --console
```

**重要：** 记下输出中的临时密码，类似：
```
[Note] A temporary password is generated for root@localhost: Abc123def!
```

#### 4. 安装 MySQL 服务
```bash
# 安装服务
mysqld --install MySQL

# 启动服务
net start MySQL
```

#### 5. 修改 root 密码
```bash
# 登录 MySQL（使用临时密码）
mysql -u root -p

# 修改密码为 root（或你想要的密码）
ALTER USER 'root'@'localhost' IDENTIFIED BY 'root';

# 刷新权限
FLUSH PRIVILEGES;

# 退出
exit;
```

---

### 方法2：安装版（简单但占空间大）

1. 双击 `mysql-installer-community-8.0.xx.msi`
2. 选择 "Developer Default" 或 "Server only"
3. 一路 Next，设置 root 密码为 `root`
4. 完成安装

---

## ✅ 验证安装

打开命令提示符，执行：

```bash
mysql -u root -p
```

输入密码后，如果能进入 MySQL 命令行，说明安装成功！

```
mysql> SELECT VERSION();
```

---

## 🎯 初始化教育平台数据库

安装完 MySQL 后，执行以下步骤：

### 方法1：使用批处理脚本
```bash
# 在项目根目录运行
init-database.bat
```

### 方法2：手动执行
```bash
# 登录 MySQL
mysql -u root -p

# 执行初始化脚本
source D:/java/education/backend/src/main/resources/sql/schema.sql
source D:/java/education/backend/src/main/resources/sql/test-data.sql

# 验证
USE education_platform;
SHOW TABLES;
SELECT * FROM user;
```

---

## 🛠️ 常用命令

```bash
# 启动 MySQL 服务
net start MySQL

# 停止 MySQL 服务
net stop MySQL

# 登录 MySQL
mysql -u root -p

# 查看所有数据库
SHOW DATABASES;

# 使用数据库
USE education_platform;

# 查看所有表
SHOW TABLES;

# 退出
exit;
```

---

## ❓ 常见问题

### Q1: 提示"net start MySQL"失败？
**A:** 以管理员身份运行命令提示符

### Q2: 忘记 root 密码？
**A:** 
1. 停止 MySQL 服务：`net stop MySQL`
2. 跳过权限启动：`mysqld --skip-grant-tables`
3. 新开命令行，登录：`mysql -u root`
4. 修改密码：
   ```sql
   USE mysql;
   UPDATE user SET authentication_string='' WHERE user='root';
   FLUSH PRIVILEGES;
   ALTER USER 'root'@'localhost' IDENTIFIED BY 'root';
   ```
5. 重启 MySQL 服务

### Q3: 端口 3306 被占用？
**A:** 修改 `my.ini` 中的端口号，并同步修改项目配置

### Q4: 提示"找不到 VCRUNTIME140_1.dll"？
**A:** 安装 Visual C++ Redistributable：
https://aka.ms/vs/17/release/vc_redist.x64.exe

---

## 📝 配置项目

MySQL 安装完成后，确保项目配置正确：

**文件：** `backend/src/main/resources/application-dev.yml`

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/education_platform?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: root  # 改成你设置的密码
```

---

## 🎉 完成！

安装完成后：
1. 执行数据库初始化脚本
2. 启动后端服务
3. 访问 http://localhost:3000

祝你使用愉快！
