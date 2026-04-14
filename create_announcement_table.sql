-- 创建公告表
USE `property_management`;

CREATE TABLE IF NOT EXISTS `announcement` (
  `announce_id` INT NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `admin_id` INT NOT NULL COMMENT '发布管理员ID',
  `title` VARCHAR(255) NOT NULL COMMENT '公告标题',
  `content` TEXT NOT NULL COMMENT '公告内容',
  `priority` INT DEFAULT 0 COMMENT '优先级',
  `publish_time` DATETIME NOT NULL COMMENT '发布时间',
  `expire_time` DATETIME DEFAULT NULL COMMENT '过期时间',
  `view_count` INT DEFAULT 0 COMMENT '查看次数',
  `target_type` VARCHAR(50) DEFAULT 'all' COMMENT '目标类型',
  `target_buildings` VARCHAR(255) DEFAULT NULL COMMENT '目标楼栋',
  PRIMARY KEY (`announce_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';

-- 插入测试数据
INSERT INTO `announcement` (`admin_id`, `title`, `content`, `priority`, `publish_time`, `target_type`) VALUES
(1, '小区停水通知', '因管道维修，本小区将于2026年3月31日上午9:00-12:00停水，请各位业主提前做好储水准备。', 1, NOW(), 'all'),
(1, '物业费缴纳通知', '2026年第一季度物业费已开始缴纳，请各位业主及时通过物业APP或线下缴费。', 0, NOW(), 'all'),
(1, '小区活动通知', '本周末将举办小区春季运动会，欢迎各位业主踊跃参加！', 0, NOW(), 'all');