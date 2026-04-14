-- 创建账单表
USE `property_management`;

CREATE TABLE IF NOT EXISTS `bill` (
  `bill_id` INT NOT NULL AUTO_INCREMENT COMMENT '账单ID',
  `bill_no` VARCHAR(50) NOT NULL COMMENT '账单编号',
  `user_id` INT NOT NULL COMMENT '用户ID',
  `house_id` INT COMMENT '房屋ID',
  `bill_type` VARCHAR(50) NOT NULL COMMENT '账单类型',
  `amount` DECIMAL(10,2) NOT NULL COMMENT '账单金额',
  `paid_amount` DECIMAL(10,2) DEFAULT 0 COMMENT '已支付金额',
  `status` VARCHAR(20) DEFAULT 'unpaid' COMMENT '状态：unpaid-未缴费，paid-已缴费',
  `bill_period` VARCHAR(20) NOT NULL COMMENT '账单周期',
  `due_date` DATE NOT NULL COMMENT '缴费期限',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `pay_time` DATETIME COMMENT '支付时间',
  `pay_method` VARCHAR(50) COMMENT '支付方式',
  `pay_transaction_id` VARCHAR(100) COMMENT '交易单号',
  `late_fee` DECIMAL(10,2) DEFAULT 0 COMMENT '滞纳金',
  `remarks` VARCHAR(255) COMMENT '备注',
  PRIMARY KEY (`bill_id`),
  FOREIGN KEY (`user_id`) REFERENCES `user`(`user_id`),
  FOREIGN KEY (`house_id`) REFERENCES `house`(`house_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='账单表';

-- 插入测试数据
INSERT INTO `bill` (`bill_no`, `user_id`, `house_id`, `bill_type`, `amount`, `status`, `bill_period`, `due_date`) VALUES
('20260301001', 1, 1, '物业费', 1200.00, 'unpaid', '2026-03', '2026-03-31'),
('20260201001', 1, 1, '水费', 85.50, 'paid', '2026-02', '2026-02-28'),
('20260201002', 1, 1, '电费', 120.00, 'paid', '2026-02', '2026-02-28'),
('20260301002', 1, 1, '燃气费', 65.00, 'unpaid', '2026-03', '2026-03-31'),
('20260301003', 2, 2, '物业费', 950.00, 'unpaid', '2026-03', '2026-03-31'),
('20260301004', 3, 3, '物业费', 750.00, 'unpaid', '2026-03', '2026-03-31');