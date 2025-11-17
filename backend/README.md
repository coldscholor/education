# 在线教育平台 - 后端服务

基于 SpringBoot 的在线教育平台后端服务

## 技术栈

- SpringBoot 2.7.18
- Spring Security + JWT
- MyBatis Plus 3.5.3.1
- MySQL 8.0
- Redis
- Maven

## 项目结构

```
backend/
├── src/main/java/com/education/
│   ├── config/              # 配置类
│   ├── controller/          # 控制器
│   ├── service/             # 业务逻辑
│   ├── mapper/              # 数据访问
│   ├── entity/              # 实体类
│   ├── dto/                 # 数据传输对象
│   ├── vo/                  # 视图对象
│   ├── security/            # 安全相关
│   ├── exception/           # 异常处理
│   ├── common/              # 公共类
│   └── util/                # 工具类
├── src/main/resources/
│   ├── mapper/              # MyBatis XML
│   ├── application.yml      # 配置文件
│   └── application-dev.yml  # 开发环境配置
└── pom.xml
```

## 开发环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Redis 5.0+

## 快速开始

### 1. 创建数据库

```sql
CREATE DATABASE education_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. 修改配置

修改 `src/main/resources/application-dev.yml` 中的数据库和Redis配置

### 3. 运行项目

```bash
mvn spring-boot:run
```

或在IDE中直接运行 `EducationPlatformApplication` 主类

### 4. 访问接口

默认端口：8080
API文档：http://localhost:8080/

## 配置说明

### 数据库配置

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/education_platform
    username: root
    password: root
```

### Redis配置

```yaml
spring:
  redis:
    host: localhost
    port: 6379
```

### JWT配置

```yaml
jwt:
  secret: online-education-platform-secret-key-2024
  expiration: 86400000  # 24小时
```

### 文件上传配置

```yaml
file:
  upload-path: ./uploads/
  access-path: /files/**
```

## API接口

详见各模块的Controller类

## 开发规范

1. 所有接口返回统一使用 `Result<T>` 包装
2. 异常统一由 `GlobalExceptionHandler` 处理
3. 使用 Lombok 简化代码
4. 遵循 RESTful API 设计规范
