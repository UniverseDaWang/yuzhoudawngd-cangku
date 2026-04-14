-- 更新房屋表结构
USE `property_management`;

-- 删除旧表（如果存在）
DROP TABLE IF EXISTS `house`;

-- 创建新表
CREATE TABLE `house` (
    `house_id` INT PRIMARY KEY AUTO_INCREMENT COMMENT '房屋ID',
    `user_id` INT COMMENT '业主ID（关联user表）',
    `building_no` VARCHAR(10) NOT NULL COMMENT '楼栋号',
    `unit_no` VARCHAR(10) COMMENT '单元号',
    `room_no` VARCHAR(10) NOT NULL COMMENT '房号',
    `area` DECIMAL(10,2) COMMENT '建筑面积（平方米）',
    `house_type` VARCHAR(20) COMMENT '户型',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-未售，1-已售，2-出租',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (`user_id`) REFERENCES `user`(`user_id`) ON DELETE SET NULL,
    UNIQUE KEY `uk_building_unit_room` (`building_no`, `unit_no`, `room_no`),
    INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='房屋表';

-- 插入测试数据
INSERT INTO `house` (`user_id`, `building_no`, `unit_no`, `room_no`, `area`, `house_type`, `status`) VALUES
(1, '1', '1', '101', 89.50, '三居室', 1),
(1, '1', '1', '201', 120.00, '四居室', 1),
(2, '2', '1', '302', 95.00, '三居室', 1),
(3, '3', '1', '101', 75.00, '两居室', 1);