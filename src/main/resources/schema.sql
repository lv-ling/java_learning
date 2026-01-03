-- 创建用户表
CREATE TABLE IF NOT EXISTS `user` (
                                      `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                      `user_name` VARCHAR(50) NOT NULL COMMENT '用户名',
    `age` INT DEFAULT NULL COMMENT '年龄',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `gender` VARCHAR(10) DEFAULT NULL COMMENT '性别',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_name` (`user_name`),
    KEY `idx_age` (`age`),
    KEY `idx_create_time` (`create_time`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 插入测试数据
INSERT INTO `user` (`user_name`, `age`, `email`, `gender`) VALUES
                                                               ('张三', 25, 'zhangsan@example.com', '男'),
                                                               ('李四', 30, 'lisi@example.com', '男'),
                                                               ('王五', 28, 'wangwu@example.com', '男'),
                                                               ('赵六', 22, 'zhaoliu@example.com', '女'),
                                                               ('孙七', 35, 'sunqi@example.com', '女');