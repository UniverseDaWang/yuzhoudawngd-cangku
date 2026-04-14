USE `property_management`;

INSERT INTO `user` (`username`, `password`, `real_name`, `phone`, `id_card`, `email`, `role`, `status`) VALUES
('user001', '123456', '张三', '13800138001', '110101199001011234', 'zhangsan@example.com', 0, 1),
('user002', '123456', '李四', '13800138002', '110101199002021234', 'lisi@example.com', 0, 1),
('user003', '123456', '王五', '13800138003', '110101199003031234', 'wangwu@example.com', 1, 1);

INSERT INTO `admin` (`username`, `password`, `real_name`, `phone`, `role_type`, `status`) VALUES
('admin', '123456', '超级管理员', '13900139000', 1, 1),
('service', '123456', '客服人员', '13900139001', 2, 1),
('engineer', '123456', '工程部', '13900139002', 3, 1),
('finance', '123456', '财务部', '13900139003', 4, 1);
