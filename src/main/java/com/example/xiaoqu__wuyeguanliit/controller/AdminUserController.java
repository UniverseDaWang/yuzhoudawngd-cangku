package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
public class AdminUserController {

    @Autowired
    private UserService userService;

    @GetMapping("/admin/user/create")
    public String createUserPage(Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        return "admin-user-create";
    }

    @PostMapping("/admin/user/create")
    public String createUser(@RequestParam String username,
                             @RequestParam String password,
                             @RequestParam String realName,
                             @RequestParam(required = false) String phone,
                             @RequestParam(required = false) String idCard,
                             @RequestParam(required = false) String email,
                             @RequestParam(required = false) Integer role,
                             HttpSession session,
                             Model model) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        if (userService.isUsernameExists(username)) {
            model.addAttribute("error", "用户名已存在，请使用其他用户名");
            model.addAttribute("username", username);
            model.addAttribute("realName", realName);
            model.addAttribute("phone", phone);
            model.addAttribute("idCard", idCard);
            model.addAttribute("email", email);
            return "admin-user-create";
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRealName(realName);
        user.setPhone(phone);
        user.setIdCard(idCard);
        user.setEmail(email);
        user.setRole(role != null ? role : 1);
        user.setStatus(1);
        user.setCreateTime(java.time.LocalDateTime.now());
        userService.createUser(user);
        return "redirect:/admin/owner";
    }
}
