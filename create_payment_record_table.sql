-- 创建支付记录表
USE `property_management`;

CREATE TABLE IF NOT EXISTS `payment_record` (
  `payment_id` INT NOT NULL AUTO_INCREMENT COMMENT '支付记录ID',
  `bill_id` INT NOT NULL COMMENT '关联账单ID',
  `user_id` INT NOT NULL COMMENT '用户ID',
  `amount` DECIMAL(10,2) NOT NULL COMMENT '支付金额',
  `payment_method` VARCHAR(50) NOT NULL COMMENT '支付方式',
  `transaction_id` VARCHAR(100) COMMENT '交易单号',
  `status` VARCHAR(20) DEFAULT 'pending' COMMENT '支付状态：pending-待支付，success-成功，failed-失败',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `pay_time` DATETIME COMMENT '支付时间',
  PRIMARY KEY (`payment_id`),
  FOREIGN KEY (`bill_id`) REFERENCES `bill`(`bill_id`),
  FOREIGN KEY (`user_id`) REFERENCES `user`(`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='支付记录表';

-- 插入测试数据
INSERT INTO `payment_record` (`bill_id`, `user_id`, `amount`, `payment_method`, `transaction_id`, `status`, `create_time`, `pay_time`) VALUES
(1, 1, 1200.00, 'wechat', 'WX20260331123456789', 'success', NOW(), NOW()),
(2, 1, 85.50, 'alipay', 'ALI20260201123456789', 'success', NOW() - INTERVAL 30 DAY, NOW() - INTERVAL 30 DAY),
(3, 1, 120.00, 'wechat', 'WX20260201987654321', 'success', NOW() - INTERVAL 30 DAY, NOW() - INTERVAL 30 DAY);