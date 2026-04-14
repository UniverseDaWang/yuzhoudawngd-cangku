CREATE TABLE IF NOT EXISTS `fee_setting` (
    `id` INT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `fee_type` VARCHAR(50) NOT NULL COMMENT '费用类型：property-物业费 water-水费 electricity-电费 parking-停车费 trash-垃圾处理费',
    `fee_name` VARCHAR(100) NOT NULL COMMENT '费用名称',
    `unit_price` DECIMAL(10,2) DEFAULT 0 COMMENT '单价(元/㎡ 或 元/吨 或 元/度 或 元/月)',
    `is_fixed` TINYINT(1) DEFAULT 0 COMMENT '是否固定费用：0-按量计算 1-固定费用',
    `status` TINYINT(1) DEFAULT 1 COMMENT '状态：0-禁用 1-启用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_fee_type` (`fee_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='费用设置表';

INSERT INTO `fee_setting` (`fee_type`, `fee_name`, `unit_price`, `is_fixed`, `status`) VALUES
('property', '物业费', 2.50, 0, 1),
('water', '水费', 3.50, 0, 1),
('electricity', '电费', 0.60, 0, 1),
('parking', '停车费', 200.00, 1, 1),
('trash', '垃圾处理费', 15.00, 1, 1);
