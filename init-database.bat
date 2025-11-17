@echo off
chcp 65001 >nul
echo ========================================
echo   在线教育平台 - 数据库初始化脚本
echo ========================================
echo.

REM 设置 MySQL 配置
set MYSQL_USER=root
set MYSQL_PASSWORD=123456
set MYSQL_HOST=localhost
set MYSQL_PORT=3306

echo 请确认以下配置信息：
echo MySQL 主机: %MYSQL_HOST%
echo MySQL 端口: %MYSQL_PORT%
echo MySQL 用户: %MYSQL_USER%
echo.
echo 如果配置不正确，请按 Ctrl+C 退出，然后修改此脚本
echo.
pause

echo.
echo [1/3] 正在创建数据库和表结构...
mysql -h%MYSQL_HOST% -P%MYSQL_PORT% -u%MYSQL_USER% -p%MYSQL_PASSWORD% < backend\src\main\resources\sql\schema.sql

if %errorlevel% neq 0 (
    echo.
    echo ❌ 数据库创建失败！
    echo 请检查：
    echo 1. MySQL 是否正在运行
    echo 2. 用户名和密码是否正确
    echo 3. 是否有足够的权限
    pause
    exit /b 1
)

echo ✅ 数据库和表结构创建成功！
echo.

echo [2/3] 正在导入测试数据...
mysql -h%MYSQL_HOST% -P%MYSQL_PORT% -u%MYSQL_USER% -p%MYSQL_PASSWORD% education_platform < backend\src\main\resources\sql\test-data.sql

if %errorlevel% neq 0 (
    echo.
    echo ⚠️  测试数据导入失败（可能是因为数据已存在）
    echo 如果是首次初始化，请检查 test-data.sql 文件
) else (
    echo ✅ 测试数据导入成功！
)

echo.
echo [3/3] 验证数据库...
mysql -h%MYSQL_HOST% -P%MYSQL_PORT% -u%MYSQL_USER% -p%MYSQL_PASSWORD% -e "USE education_platform; SHOW TABLES; SELECT COUNT(*) as table_count FROM information_schema.tables WHERE table_schema='education_platform';"

echo.
echo ========================================
echo   数据库初始化完成！
echo ========================================
echo.
echo 测试账号：
echo   管理员: admin / admin123
echo   教师:   teacher1 / teacher123
echo   学生:   student1 / student123
echo.
echo 现在可以启动后端服务了！
echo.
pause
