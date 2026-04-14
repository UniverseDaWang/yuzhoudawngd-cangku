package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.service.AdminService;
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
public class AdminProfileController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/admin/profile")
    public String profile(Model model, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/login";
        }
        
        Admin updatedAdmin = adminService.getAdminById(admin.getAdminId());
        model.addAttribute("admin", updatedAdmin);
        return "admin-profile";
    }

    @PostMapping("/admin/profile/update")
    public String updateProfile(@RequestParam String realName,
                               @RequestParam String phone,
                               @RequestParam(required = false) String password,
                               @RequestParam(required = false) String confirmPassword,
                               @RequestParam(required = false, defaultValue = "false") String changePassword,
                               HttpSession session,
                               Model model) {
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/login";
        }
        
        if ("true".equals(changePassword) && password != null && !password.isEmpty()) {
            if (!password.equals(confirmPassword)) {
                model.addAttribute("error", "两次输入的密码不一致");
                Admin updatedAdmin = adminService.getAdminById(admin.getAdminId());
                model.addAttribute("admin", updatedAdmin);
                return "admin-profile";
            }
            if (password.length() < 6) {
                model.addAttribute("error", "密码长度不能少于6位");
                Admin updatedAdmin = adminService.getAdminById(admin.getAdminId());
                model.addAttribute("admin", updatedAdmin);
                return "admin-profile";
            }
        }
        
        Admin updatedAdmin = adminService.getAdminById(admin.getAdminId());
        updatedAdmin.setRealName(realName);
        updatedAdmin.setPhone(phone);
        
        if ("true".equals(changePassword) && password != null && !password.isEmpty()) {
            updatedAdmin.setPassword(password);
        }
        
        adminService.updateAdmin(updatedAdmin);
        
        session.setAttribute("admin", updatedAdmin);
        return "redirect:/admin/profile?success=true";
    }

    @PostMapping("/admin/profile/avatar")
    @ResponseBody
    public String updateAvatar(@RequestParam("avatar") MultipartFile avatarFile,
                              HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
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

            Admin updatedAdmin = adminService.getAdminById(admin.getAdminId());
            updatedAdmin.setAvatar(avatarPath);
            adminService.updateAdmin(updatedAdmin);

            session.setAttribute("admin", updatedAdmin);

            return "{\"success\": true, \"avatar\": \"" + avatarPath + "\"}";
        } catch (IOException e) {
            e.printStackTrace();
            return "{\"success\": false, \"message\": \"上传失败: " + e.getMessage() + "\"}";
        }
    }
}
