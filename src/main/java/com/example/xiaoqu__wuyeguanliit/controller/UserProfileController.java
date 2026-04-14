package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

@Controller
public class UserProfileController {

    @Autowired
    private UserService userService;

    @GetMapping("/user/profile")
    public String profile(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        User currentUser = userService.getUserById(user.getUserId());
        model.addAttribute("user", currentUser);
        return "user-profile";
    }

    @GetMapping("/user/settings")
    public String settings(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        User currentUser = userService.getUserById(user.getUserId());
        model.addAttribute("user", currentUser);
        return "user-settings";
    }

    @PostMapping("/user/profile/update")
    public String updateProfile(@RequestParam String realName,
                               @RequestParam String phone,
                               @RequestParam(required = false) String email,
                               @RequestParam(required = false) String password,
                               HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        User currentUser = userService.getUserById(user.getUserId());
        currentUser.setRealName(realName);
        currentUser.setPhone(phone);
        if (email != null && !email.isEmpty()) {
            currentUser.setEmail(email);
        }
        if (password != null && !password.isEmpty()) {
            currentUser.setPassword(password);
        }
        userService.updateUser(currentUser);
        
        session.setAttribute("user", currentUser);
        return "redirect:/user/profile?success=true";
    }

    @PostMapping("/user/password/update")
    public String updatePassword(@RequestParam String oldPassword,
                                @RequestParam String newPassword,
                                HttpSession session,
                                Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        User currentUser = userService.getUserById(user.getUserId());
        
        if (!currentUser.getPassword().equals(oldPassword)) {
            model.addAttribute("error", "原密码错误");
            return "user-settings";
        }
        
        currentUser.setPassword(newPassword);
        userService.updateUser(currentUser);
        session.setAttribute("user", currentUser);
        
        return "redirect:/user/settings?success=true";
    }

    @GetMapping("/user/payment-detail")
    public String paymentDetail(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        return "user-payment-detail";
    }

    @PostMapping("/user/profile/avatar")
    @ResponseBody
    public String updateAvatar(@RequestParam("avatar") MultipartFile avatarFile,
                              HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "{\"success\": false, \"message\": \"请先登录\"}";
        }

        if (avatarFile == null || avatarFile.isEmpty()) {
            return "{\"success\": false, \"message\": \"请选择图片\"}";
        }

        try {
            String uploadDir = System.getProperty("user.dir") + File.separator + "uploads" + File.separator + "avatar" + File.separator;
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String originalFilename = avatarFile.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String newFilename = UUID.randomUUID().toString() + extension;
            String avatarPath = "/uploads/avatar/" + newFilename;

            File destFile = new File(uploadDir + newFilename);
            try (InputStream input = avatarFile.getInputStream();
                 FileOutputStream output = new FileOutputStream(destFile)) {
                byte[] buffer = new byte[8192];
                int bytesRead;
                while ((bytesRead = input.read(buffer)) != -1) {
                    output.write(buffer, 0, bytesRead);
                }
            }

            User currentUser = userService.getUserById(user.getUserId());
            currentUser.setAvatar(avatarPath);
            userService.updateUser(currentUser);

            session.setAttribute("user", currentUser);

            return "{\"success\": true, \"avatar\": \"" + avatarPath + "\"}";
        } catch (IOException e) {
            e.printStackTrace();
            return "{\"success\": false, \"message\": \"上传失败: " + e.getMessage() + "\"}";
        }
    }
}
