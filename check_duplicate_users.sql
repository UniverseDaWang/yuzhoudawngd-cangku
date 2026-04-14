-- 检查user表和admin表中是否有相同的用户名
SELECT 
    u.username as user_username,
    u.user_id as user_id,
    a.username as admin_username,
    a.admin_id as admin_id
FROM user u
JOIN admin a ON u.username = a.username;
