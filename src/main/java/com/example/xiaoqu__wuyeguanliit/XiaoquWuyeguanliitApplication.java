package com.example.xiaoqu__wuyeguanliit;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@MapperScan("com.example.xiaoqu__wuyeguanliit.mapper")
@ComponentScan("com.example.xiaoqu__wuyeguanliit")
@EnableScheduling
public class XiaoquWuyeguanliitApplication {

    public static void main(String[] args) {
        SpringApplication.run(XiaoquWuyeguanliitApplication.class, args);
    }
}
