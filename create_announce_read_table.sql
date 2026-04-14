CREATE TABLE IF NOT EXISTS `announce_read` (
    `id` INT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id` INT NOT NULL COMMENT '用户ID',
    `announce_id` INT NOT NULL COMMENT '公告ID',
    `read_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '阅读时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_announce` (`user_id`, `announce_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_announce_id` (`announce_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户公告已读记录表';
