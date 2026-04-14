-- 为admin表添加超级管理员标识字段
ALTER TABLE `admin` ADD COLUMN `is_super_admin` TINYINT(1) DEFAULT 0 COMMENT '是否超级管理员: 0-否 1-是' AFTER `role_type`;

-- 将现有的超级管理员账号设置为超级管理员
UPDATE `admin` SET `is_super_admin` = 1 WHERE `real_name` = '超级管理员';

-- 查看结果
SELECT `admin_id`, `username`, `real_name`, `is_super_admin` FROM `admin`;
