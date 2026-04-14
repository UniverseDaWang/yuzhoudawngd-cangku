USE `property_management`;

ALTER TABLE `facility` ADD COLUMN `photo` VARCHAR(500) COMMENT '设施照片路径' AFTER `description`;
