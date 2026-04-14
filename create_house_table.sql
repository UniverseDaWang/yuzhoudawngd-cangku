-- 创建房屋表
USE `property_management`;

CREATE TABLE IF NOT EXISTS `house` (
  `house_id` INT NOT NULL AUTO_INCREMENT COMMENT '房屋ID',
  `user_id` INT NOT NULL COMMENT '业主ID',
  `building_no` VARCHAR(50) NOT NULL COMMENT '楼栋号',
  `unit_no` VARCHAR(50) NOT NULL COMMENT '单元号',
  `room_no` VARCHAR(50) NOT NULL COMMENT '房间号',
  `area` DECIMAL(10,2) NOT NULL COMMENT '建筑面积',
  `house_type` VARCHAR(50) DEFAULT NULL COMMENT '房屋类型',
  `status` INT DEFAULT 1 COMMENT '状态(1-已入住, 0-未入住)',
  `floor` VARCHAR(20) DEFAULT NULL COMMENT '楼层',
  `orientation` VARCHAR(20) DEFAULT NULL COMMENT '朝向',
  `decoration` VARCHAR(50) DEFAULT NULL COMMENT '装修情况',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`house_id`),
  KEY `user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='房屋表';

-- 插入测试数据
INSERT INTO `house` (`user_id`, `building_no`, `unit_no`, `room_no`, `area`, `house_type`, `status`, `floor`, `orientation`, `decoration`) VALUES
(1, '1', '1', '101', 89.50, '三居室', 1, '1', '南北通透', '精装修'),
(1, '1', '1', '201', 120.00, '四居室', 1, '2', '南向', '豪华装修'),
(2, '2', '1', '302', 95.00, '三居室', 1, '3', '东向', '简装修'),
(3, '3', '1', '101', 75.00, '两居室', 1, '1', '西向', '精装修');