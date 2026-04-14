package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.dto.LoginRequest;
import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.service.AdminService;
import com.example.xiaoqu__wuyeguanliit.service.UserService;
import org.springframework.web.bind.annotation.RequestBody;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDateTime;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @Autowired
    private AdminService adminService;

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    @ResponseBody
    public Map<String, Object> login(@RequestParam String username,
                        @RequestParam String password,
                        @RequestParam String userType,
                        HttpSession session,
                        Model model) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            LoginRequest request = new LoginRequest();
            request.setUsername(username);
            request.setPassword(password);

            if ("admin".equals(userType)) {
                Admin admin = adminService.login(request);
                if (admin != null) {
                    if (admin.getStatus() == 0) {
                        result.put("success", false);
                        result.put("message", "该账号已被禁用，无法登录");
                        return result;
                    }
                    
                    admin.setLastLoginTime(LocalDateTime.now());
                    adminService.updateAdmin(admin);
                    
                    session.setAttribute("admin", admin);
                    session.setAttribute("userType", "admin");
                    result.put("success", true);
                    result.put("message", "登录成功");
                    result.put("redirect", "/admin/dashboard");
                    return result;
                }
            } else {
                User user = userService.login(request);
                if (user != null) {
                    user.setLastLoginTime(LocalDateTime.now());
                    userService.updateUser(user);
                    
                    session.setAttribute("user", user);
                    session.setAttribute("userType", "user");
                    result.put("success", true);
                    result.put("message", "登录成功");
                    result.put("redirect", "/user/home");
                    return result;
                }
            }

            result.put("success", false);
            result.put("message", "用户名或密码错误");
            return result;
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
            return result;
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        String userType = (String) session.getAttribute("userType");
        session.invalidate();
        if ("admin".equals(userType)) {
            return "redirect:/login";
        } else {
            return "redirect:/login";
        }
    }
}
