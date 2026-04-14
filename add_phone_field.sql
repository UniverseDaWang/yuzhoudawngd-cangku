-- 为 work_order 表添加 phone 字段
USE `property_management`;

-- 添加 phone 字段（如果字段已存在会报错，可以忽略）
ALTER TABLE `work_order` 
ADD COLUMN `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话' AFTER `status`;