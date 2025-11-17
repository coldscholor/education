# 环境检查脚本

## Windows 环境检查

在 PowerShell 中运行：

```powershell
# 检查 Java
Write-Host "检查 Java..." -ForegroundColor Green
java -version
if ($LASTEXITCODE -eq 0) { Write-Host "✓ Java 已安装" -ForegroundColor Green } else { Write-Host "✗ Java 未安装" -ForegroundColor Red }

# 检查 Maven
Write-Host "`n检查 Maven..." -ForegroundColor Green
mvn -version
if ($LASTEXITCODE -eq 0) { Write-Host "✓ Maven 已安装" -ForegroundColor Green } else { Write-Host "✗ Maven 未安装" -ForegroundColor Red }

# 检查 MySQL
Write-Host "`n检查 MySQL..." -ForegroundColor Green
mysql --version
if ($LASTEXITCODE -eq 0) { Write-Host "✓ MySQL 已安装" -ForegroundColor Green } else { Write-Host "✗ MySQL 未安装" -ForegroundColor Red }

# 检查 Node.js
Write-Host "`n检查 Node.js..." -ForegroundColor Green
node -v
if ($LASTEXITCODE -eq 0) { Write-Host "✓ Node.js 已安装" -ForegroundColor Green } else { Write-Host "✗ Node.js 未安装" -ForegroundColor Red }

# 检查 npm
Write-Host "`n检查 npm..." -ForegroundColor Green
npm -v
if ($LASTEXITCODE -eq 0) { Write-Host "✓ npm 已安装" -ForegroundColor Green } else { Write-Host "✗ npm 未安装" -ForegroundColor Red }

# 检查端口占用
Write-Host "`n检查端口占用..." -ForegroundColor Green
$port8080 = Get-NetTCPConnection -LocalPort 8080 -ErrorAction SilentlyContinue
if ($port8080) { Write-Host "✗ 端口 8080 已被占用" -ForegroundColor Red } else { Write-Host "✓ 端口 8080 可用" -ForegroundColor Green }

$port3000 = Get-NetTCPConnection -LocalPort 3000 -ErrorAction SilentlyContinue
if ($port3000) { Write-Host "✗ 端口 3000 已被占用" -ForegroundColor Red } else { Write-Host "✓ 端口 3000 可用" -ForegroundColor Green }

Write-Host "`n环境检查完成！" -ForegroundColor Cyan
```

## Linux/Mac 环境检查

在终端中运行：

```bash
#!/bin/bash

echo "=== 环境检查开始 ==="

# 检查 Java
echo -e "\n检查 Java..."
if command -v java &> /dev/null; then
    java -version
    echo "✓ Java 已安装"
else
    echo "✗ Java 未安装"
fi

# 检查 Maven
echo -e "\n检查 Maven..."
if command -v mvn &> /dev/null; then
    mvn -version
    echo "✓ Maven 已安装"
else
    echo "✗ Maven 未安装"
fi

# 检查 MySQL
echo -e "\n检查 MySQL..."
if command -v mysql &> /dev/null; then
    mysql --version
    echo "✓ MySQL 已安装"
else
    echo "✗ MySQL 未安装"
fi

# 检查 Redis
echo -e "\n检查 Redis..."
if command -v redis-cli &> /dev/null; then
    redis-cli --version
    echo "✓ Redis 已安装"
else
    echo "✗ Redis 未安装（可选）"
fi

# 检查 Node.js
echo -e "\n检查 Node.js..."
if command -v node &> /dev/null; then
    node -v
    echo "✓ Node.js 已安装"
else
    echo "✗ Node.js 未安装"
fi

# 检查 npm
echo -e "\n检查 npm..."
if command -v npm &> /dev/null; then
    npm -v
    echo "✓ npm 已安装"
else
    echo "✗ npm 未安装"
fi

# 检查端口占用
echo -e "\n检查端口占用..."
if lsof -Pi :8080 -sTCP:LISTEN -t >/dev/null 2>&1; then
    echo "✗ 端口 8080 已被占用"
else
    echo "✓ 端口 8080 可用"
fi

if lsof -Pi :3000 -sTCP:LISTEN -t >/dev/null 2>&1; then
    echo "✗ 端口 3000 已被占用"
else
    echo "✓ 端口 3000 可用"
fi

echo -e "\n=== 环境检查完成 ==="
```

## 手动检查清单

### 必需环境

- [ ] JDK 1.8+ 已安装
- [ ] Maven 3.6+ 已安装
- [ ] MySQL 8.0+ 已安装并运行
- [ ] Node.js 16+ 已安装
- [ ] npm 已安装

### 可选环境

- [ ] Redis 已安装并运行（用于缓存）
- [ ] Git 已安装（用于版本控制）

### 端口检查

- [ ] 8080 端口未被占用（后端）
- [ ] 3000 端口未被占用（前端）
- [ ] 3306 端口未被占用（MySQL）
- [ ] 6379 端口未被占用（Redis）

### 数据库检查

- [ ] MySQL 服务已启动
- [ ] 可以使用 root 账号登录
- [ ] education_platform 数据库已创建
- [ ] 所有表已创建成功

### 项目文件检查

- [ ] backend/pom.xml 存在
- [ ] backend/src/main/resources/application-dev.yml 已配置
- [ ] frontend/package.json 存在
- [ ] frontend/node_modules 已安装（运行 npm install）

## 安装缺失的环境

### 安装 JDK

**Windows**:
1. 访问 Oracle 官网下载 JDK
2. 运行安装程序
3. 配置环境变量 JAVA_HOME

**Mac**:
```bash
brew install openjdk@8
```

**Linux**:
```bash
sudo apt install openjdk-8-jdk
```

### 安装 Maven

**Windows**:
1. 下载 Maven 二进制包
2. 解压到指定目录
3. 配置环境变量

**Mac**:
```bash
brew install maven
```

**Linux**:
```bash
sudo apt install maven
```

### 安装 MySQL

**Windows**:
1. 下载 MySQL Installer
2. 运行安装程序
3. 配置 root 密码

**Mac**:
```bash
brew install mysql
brew services start mysql
```

**Linux**:
```bash
sudo apt install mysql-server
sudo systemctl start mysql
```

### 安装 Node.js

**Windows/Mac/Linux**:
访问 https://nodejs.org 下载安装包

或使用包管理器：
```bash
# Mac
brew install node

# Linux
sudo apt install nodejs npm
```

### 安装 Redis（可选）

**Windows**:
下载 Redis for Windows

**Mac**:
```bash
brew install redis
brew services start redis
```

**Linux**:
```bash
sudo apt install redis-server
sudo systemctl start redis
```

## 验证安装

运行以下命令验证：

```bash
java -version    # 应显示 Java 版本
mvn -version     # 应显示 Maven 版本
mysql --version  # 应显示 MySQL 版本
node -v          # 应显示 Node.js 版本
npm -v           # 应显示 npm 版本
redis-cli ping   # 应返回 PONG（如果安装了Redis）
```

## 下一步

环境检查通过后，请查看：
- `QUICK_START.md` - 快速启动指南
- `TESTING_GUIDE.md` - 详细测试指南
