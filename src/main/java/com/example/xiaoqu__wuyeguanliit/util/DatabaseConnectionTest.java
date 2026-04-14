package com.example.xiaoqu__wuyeguanliit.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConnectionTest implements CommandLineRunner {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) throws Exception {
        try {
            String result = jdbcTemplate.queryForObject("SELECT 'Database connection successful!' as message", String.class);
            System.out.println("========================================");
            System.out.println("数据库连接测试");
            System.out.println("========================================");
            System.out.println("状态: 成功");
            System.out.println("消息: " + result);
            System.out.println("========================================");
            
            jdbcTemplate.query("SELECT username, real_name, phone FROM admin LIMIT 5", (rs) -> {
                System.out.println("管理员账号: " + rs.getString("username") + 
                                 ", 姓名: " + rs.getString("real_name") + 
                                 ", 电话: " + rs.getString("phone"));
            });
            
            System.out.println("========================================");
            
        } catch (Exception e) {
            System.out.println("========================================");
            System.out.println("数据库连接测试");
            System.out.println("========================================");
            System.out.println("状态: 失败");
            System.out.println("错误信息: " + e.getMessage());
            System.out.println("========================================");
            throw e;
        }
    }
}
