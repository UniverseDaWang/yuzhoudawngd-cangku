USE `property_management`;

CREATE TABLE IF NOT EXISTS `system_config` (
  `config_id` INT NOT NULL AUTO_INCREMENT COMMENT '配置ID',
  `config_key` VARCHAR(100) NOT NULL COMMENT '配置键',
  `config_value` TEXT COMMENT '配置值',
  `config_type` VARCHAR(50) COMMENT '配置类型',
  `description` VARCHAR(200) COMMENT '描述',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`config_id`),
  UNIQUE KEY `uk_config_key` (`config_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统配置表';

INSERT INTO `system_config` (`config_key`, `config_value`, `config_type`, `description`) VALUES
('community_name', '阳光花园小区', 'basic', '小区名称'),
('community_address', '某市某区某街道123号', 'basic', '小区地址'),
('property_fee_rate', '3.5', 'fee', '物业费单价（元/平方米）'),
('water_price', '4.5', 'fee', '水费单价（元/吨）'),
('electricity_price', '0.6', 'fee', '电费单价（元/度）'),
('gas_price', '3.2', 'fee', '燃气费单价（元/立方米）'),
('parking_fee_monthly', '300', 'fee', '月租车位费（元/月）'),
('garbage_fee', '20', 'fee', '垃圾清运费（元/月）');
