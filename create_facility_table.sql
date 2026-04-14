USE `property_management`;

CREATE TABLE IF NOT EXISTS `facility` (
  `facility_id` INT NOT NULL AUTO_INCREMENT COMMENT '设施ID',
  `facility_name` VARCHAR(100) NOT NULL COMMENT '设施名称',
  `location` VARCHAR(200) COMMENT '位置',
  `status` VARCHAR(20) DEFAULT '正常' COMMENT '状态：正常-正常，维护中-维护中，故障-故障',
  `description` TEXT COMMENT '描述',
  `last_maintenance_date` DATETIME COMMENT '上次维护日期',
  `next_maintenance_date` DATETIME COMMENT '下次维护日期',
  `type` VARCHAR(50) COMMENT '设施类型',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`facility_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设施设备表';

INSERT INTO `facility` (`facility_name`, `location`, `status`, `description`, `type`) VALUES
('电梯-1栋A', '1栋A单元', '正常', '1栋A单元电梯，运行良好', '电梯'),
('电梯-1栋B', '1栋B单元', '正常', '1栋B单元电梯，运行良好', '电梯'),
('电梯-2栋A', '2栋A单元', '维护中', '2栋A单元电梯，定期维护中', '电梯'),
('健身器材', '小区广场', '正常', '小区公共健身区设备', '健身设施'),
('儿童游乐设施', '小区花园', '正常', '小区儿童游乐区设备', '游乐设施'),
('消防栓-1栋', '1栋大厅', '正常', '1栋消防栓设备检查正常', '消防设施'),
('监控摄像头-大门', '小区大门', '正常', '大门监控摄像头运行正常', '监控设备'),
('门禁系统-1栋', '1栋入口', '正常', '1栋门禁系统运行正常', '门禁系统');
