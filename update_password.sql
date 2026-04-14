-- 更新管理员密码为BCrypt加密的123456
UPDATE `admin` SET `password` = '$2a$10$7JB720yubVSZvUI0rEqK/.VqLZvZpJvPTvQfqvQqZzZtYhXm5q5Wq' WHERE `username` IN ('admin', 'customer1', 'engineer1', 'finance1');

-- 更新用户密码为BCrypt加密的123456
UPDATE `user` SET `password` = '$2a$10$7JB720yubVSZvUI0rEqK/.VqLZvZpJvPTvQfqvQqZzZtYhXm5q5Wq' WHERE `username` IN ('user001', 'user002', 'user003');

-- 验证更新结果
SELECT '管理员密码更新:' as info, username, password FROM admin;
SELECT '用户密码更新:' as info, username, password FROM user;
