-- ========================================
-- 在线教育平台 - 完整数据库初始化脚本
-- ========================================
-- 使用方法：
-- 1. 登录 MySQL: mysql -u root -p
-- 2. 执行此文件: source D:/java/education/init-all.sql
-- ========================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS education_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE education_platform;

-- 如果需要重置数据库，取消下面的注释
-- DROP DATABASE IF EXISTS education_platform;
-- CREATE DATABASE education_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
-- USE education_platform;

-- 导入表结构
SOURCE backend/src/main/resources/sql/schema.sql;

-- 导入测试数据
SOURCE backend/src/main/resources/sql/test-data.sql;

-- 验证数据
SELECT '========================================' as '';
SELECT '数据库初始化完成！' as '';
SELECT '========================================' as '';
SELECT '' as '';

SELECT '表统计：' as '';
SELECT COUNT(*) as '表数量' FROM information_schema.tables WHERE table_schema='education_platform';
SELECT '' as '';

SELECT '用户统计：' as '';
SELECT COUNT(*) as '用户数量' FROM user;
SELECT username, role as '角色' FROM user;
SELECT '' as '';

SELECT '课程统计：' as '';
SELECT COUNT(*) as '课程数量' FROM course;
SELECT '' as '';

SELECT '========================================' as '';
SELECT '测试账号：' as '';
SELECT '  管理员: admin / admin123' as '';
SELECT '  教师:   teacher1 / teacher123' as '';
SELECT '  学生:   student1 / student123' as '';
SELECT '========================================' as '';
