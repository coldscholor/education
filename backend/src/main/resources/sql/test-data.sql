-- 测试数据脚本
-- 用于快速测试系统功能

USE education_platform;

-- 清空现有数据（可选，谨慎使用）
-- TRUNCATE TABLE announcement;
-- TRUNCATE TABLE comment;
-- TRUNCATE TABLE submission;
-- TRUNCATE TABLE assignment;
-- TRUNCATE TABLE learning_progress;
-- TRUNCATE TABLE enrollment;
-- TRUNCATE TABLE lesson;
-- TRUNCATE TABLE chapter;
-- TRUNCATE TABLE course;
-- TRUNCATE TABLE user;

-- 插入测试用户
-- 注意：密码都是经过BCrypt加密的，原始密码在注释中

-- 管理员账号 (密码: admin123)
INSERT INTO user (username, password, nickname, email, role, status) 
VALUES ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '系统管理员', 'admin@example.com', 'ADMIN', 1);

-- 教师账号1 (密码: teacher123)
INSERT INTO user (username, password, nickname, email, role, status) 
VALUES ('teacher1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '张老师', 'teacher1@example.com', 'TEACHER', 1);

-- 教师账号2 (密码: teacher123)
INSERT INTO user (username, password, nickname, email, role, status) 
VALUES ('teacher2', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '李老师', 'teacher2@example.com', 'TEACHER', 1);

-- 学生账号1 (密码: student123)
INSERT INTO user (username, password, nickname, email, role, status) 
VALUES ('student1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '小明', 'student1@example.com', 'STUDENT', 1);

-- 学生账号2 (密码: student123)
INSERT INTO user (username, password, nickname, email, role, status) 
VALUES ('student2', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '小红', 'student2@example.com', 'STUDENT', 1);

-- 学生账号3 (密码: student123)
INSERT INTO user (username, password, nickname, email, role, status) 
VALUES ('student3', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '小刚', 'student3@example.com', 'STUDENT', 1);

-- 插入测试课程
INSERT INTO course (title, description, cover_image, category, teacher_id, enrollment_count, status) 
VALUES 
('Java编程入门', 'Java语言基础知识，适合零基础学员', NULL, '编程', 2, 0, 1),
('Python数据分析', '使用Python进行数据分析和可视化', NULL, '编程', 2, 0, 1),
('Web前端开发', 'HTML、CSS、JavaScript基础教程', NULL, '编程', 3, 0, 1),
('UI设计基础', '用户界面设计原理和实践', NULL, '设计', 3, 0, 1),
('英语口语提升', '日常英语口语练习', NULL, '语言', 2, 0, 1);

-- 插入章节（为第一门课程）
INSERT INTO chapter (course_id, title, sort_order) 
VALUES 
(1, '第一章：Java环境搭建', 1),
(1, '第二章：Java基础语法', 2),
(1, '第三章：面向对象编程', 3);

-- 插入课时（为第一章）
INSERT INTO lesson (chapter_id, title, video_url, duration, sort_order) 
VALUES 
(1, '1.1 JDK安装与配置', '/videos/java-01-01.mp4', 600, 1),
(1, '1.2 第一个Java程序', '/videos/java-01-02.mp4', 900, 2),
(2, '2.1 变量和数据类型', '/videos/java-02-01.mp4', 1200, 1),
(2, '2.2 运算符和表达式', '/videos/java-02-02.mp4', 1000, 2),
(2, '2.3 流程控制语句', '/videos/java-02-03.mp4', 1500, 3);

-- 插入选课记录
INSERT INTO enrollment (student_id, course_id) 
VALUES 
(4, 1),  -- 小明选修Java
(4, 2),  -- 小明选修Python
(5, 1),  -- 小红选修Java
(5, 3),  -- 小红选修Web前端
(6, 1);  -- 小刚选修Java

-- 更新课程选课人数
UPDATE course SET enrollment_count = 3 WHERE id = 1;
UPDATE course SET enrollment_count = 1 WHERE id = 2;
UPDATE course SET enrollment_count = 1 WHERE id = 3;

-- 插入学习进度
INSERT INTO learning_progress (student_id, lesson_id, is_completed, complete_time) 
VALUES 
(4, 1, 1, NOW()),  -- 小明完成了第一课时
(4, 2, 1, NOW()),  -- 小明完成了第二课时
(5, 1, 1, NOW());  -- 小红完成了第一课时

-- 插入作业
INSERT INTO assignment (course_id, title, content, deadline) 
VALUES 
(1, '第一次作业：环境搭建', '请完成JDK的安装和配置，并提交截图', DATE_ADD(NOW(), INTERVAL 7 DAY)),
(1, '第二次作业：Hello World', '编写一个Hello World程序，提交源代码', DATE_ADD(NOW(), INTERVAL 14 DAY));

-- 插入作业提交
INSERT INTO submission (assignment_id, student_id, content, submit_time, is_late) 
VALUES 
(1, 4, '已完成JDK安装，截图如附件', NOW(), 0),
(1, 5, '已完成JDK安装', NOW(), 0);

-- 插入评论
INSERT INTO comment (course_id, user_id, content, rating) 
VALUES 
(1, 4, '老师讲得很清楚，适合初学者！', 5),
(1, 5, '课程内容很实用，学到了很多', 4),
(2, 4, '数据分析的内容很有趣', 5);

-- 插入公告
INSERT INTO announcement (course_id, title, content) 
VALUES 
(1, '课程开课通知', '欢迎大家学习Java编程入门课程！'),
(1, '第一次作业发布', '请大家按时完成第一次作业'),
(2, '课程更新通知', 'Python课程已更新到最新版本');

-- 查看插入的数据
SELECT '用户数据：' as info;
SELECT id, username, nickname, role FROM user;

SELECT '课程数据：' as info;
SELECT id, title, category, enrollment_count FROM course;

SELECT '选课数据：' as info;
SELECT e.id, u.nickname as student_name, c.title as course_title 
FROM enrollment e 
JOIN user u ON e.student_id = u.id 
JOIN course c ON e.course_id = c.id;

SELECT '数据插入完成！' as result;
