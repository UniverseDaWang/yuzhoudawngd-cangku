package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class AdminOwnerController {

    @Autowired
    private UserService userService;

    @GetMapping("/admin/owner")
    public String ownerList(@RequestParam(required = false) String keyword, Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        List<User> users;
        if (keyword != null && !keyword.trim().isEmpty()) {
            try {
                Integer userId = Integer.parseInt(keyword.trim());
                User user = userService.getUserById(userId);
                users = user != null ? java.util.Collections.singletonList(user) : new java.util.ArrayList<>();
            } catch (NumberFormatException e) {
                users = new java.util.ArrayList<>();
            }
        } else {
            users = userService.getAllUsers();
        }
        model.addAttribute("users", users);
        model.addAttribute("keyword", keyword);
        return "admin-owner";
    }

    @GetMapping("/admin/owner/create")
    public String createOwnerPage(Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        return "admin-owner-create";
    }

    @PostMapping("/admin/owner/create")
    public String createOwner(@RequestParam String username,
                              @RequestParam String password,
                              @RequestParam String realName,
                              @RequestParam(required = false) String phone,
                              @RequestParam(required = false) String idCard,
                              @RequestParam(required = false) String email,
                              HttpSession session,
                              Model model) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRealName(realName);
        user.setPhone(phone);
        user.setIdCard(idCard);
        user.setEmail(email);
        
        String error = userService.validateUser(user, null);
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("username", username);
            model.addAttribute("realName", realName);
            model.addAttribute("phone", phone);
            model.addAttribute("idCard", idCard);
            model.addAttribute("email", email);
            return "admin-owner-create";
        }
        
        user.setRole(1);
        user.setStatus(1);
        user.setCreateTime(java.time.LocalDateTime.now());
        userService.createUser(user);
        return "redirect:/admin/owner";
    }

    @GetMapping("/admin/owner/{id}/delete")
    public String deleteOwner(@PathVariable Integer id, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        userService.deleteUser(id);
        return "redirect:/admin/owner";
    }

    @GetMapping("/admin/owner/{id}/edit")
    public String editOwnerPage(@PathVariable Integer id, Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        User user = userService.getUserById(id);
        if (user == null) {
            return "redirect:/admin/owner";
        }
        model.addAttribute("user", user);
        return "admin-owner-edit";
    }

    @PostMapping("/admin/owner/{id}/edit")
    public String editOwner(@PathVariable Integer id,
                           @RequestParam String username,
                           @RequestParam(required = false) String password,
                           @RequestParam String realName,
                           @RequestParam(required = false) String phone,
                           @RequestParam(required = false) String idCard,
                           @RequestParam(required = false) String email,
                           @RequestParam Integer status,
                           HttpSession session,
                           Model model) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        User existingUser = userService.getUserById(id);
        if (existingUser == null) {
            return "redirect:/admin/owner";
        }
        
        existingUser.setUsername(username);
        if (password != null && !password.isEmpty()) {
            existingUser.setPassword(password);
        }
        existingUser.setRealName(realName);
        existingUser.setPhone(phone);
        existingUser.setIdCard(idCard);
        existingUser.setEmail(email);
        
        String error = userService.validateUser(existingUser, id);
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("user", existingUser);
            return "admin-owner-edit";
        }
        
        existingUser.setStatus(status);
        userService.updateUser(existingUser);
        return "redirect:/admin/owner";
    }
}
