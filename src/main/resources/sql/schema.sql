-- 创建数据库
CREATE DATABASE IF NOT EXISTS java_learning DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE java_learning;

-- 用户表
CREATE TABLE IF NOT EXISTS user (
                                    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
                                    user_name VARCHAR(50) NOT NULL COMMENT '用户名',
    age INT COMMENT '年龄',
    email VARCHAR(100) COMMENT '邮箱',
    gender TINYINT DEFAULT 0 COMMENT '性别：0-未知，1-男，2-女',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    INDEX idx_username (user_name),
    INDEX idx_email (email)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 插入测试数据
INSERT INTO user (user_name, age, email, gender) VALUES
                                                     ('张三', 25, 'zhangsan@example.com', 1),
                                                     ('李四', 30, 'lisi@example.com', 1),
                                                     ('王五', 28, 'wangwu@example.com', 1),
                                                     ('赵六', 22, 'zhaoliu@example.com', 2),
                                                     ('孙七', 35, 'sunqi@example.com', 2);