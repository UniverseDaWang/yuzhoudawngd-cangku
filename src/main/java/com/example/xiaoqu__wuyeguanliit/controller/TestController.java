package com.example.xiaoqu__wuyeguanliit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

    @GetMapping("/test-parking")
    public String testParking() {
        return "user-parking";
    }
    
    @GetMapping("/test-parking-rent")
    public String testParkingRent() {
        return "user-parking-rent";
    }
}
