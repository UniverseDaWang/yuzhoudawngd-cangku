package com.example.xiaoqu__wuyeguanliit.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordEncoder {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        String plainPassword = "123456";
        String encodedPassword = encoder.encode(plainPassword);
        
        System.out.println("明文密码: " + plainPassword);
        System.out.println("BCrypt加密后: " + encodedPassword);
        
        boolean matches = encoder.matches(plainPassword, encodedPassword);
        System.out.println("验证结果: " + matches);
    }
}
