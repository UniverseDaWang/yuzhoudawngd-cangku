package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class AdminManagementController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/admin/admin")
    public String adminList(Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        List<Admin> admins = adminService.getAllAdmins();
        model.addAttribute("admins", admins);
        return "admin-admin";
    }

    @GetMapping("/admin/admin/create")
    public String createAdminPage(Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        return "admin-admin-create";
    }

    @PostMapping("/admin/admin/create")
    public String createAdmin(@RequestParam String username,
                                  @RequestParam String password,
                                  @RequestParam String realName,
                                  @RequestParam String phone,
                                  @RequestParam Integer roleType,
                                  HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Admin admin = new Admin();
        admin.setUsername(username);
        admin.setPassword(password);
        admin.setRealName(realName);
        admin.setPhone(phone);
        admin.setRoleType(roleType);
        admin.setStatus(1);
        adminService.createAdmin(admin);
        return "redirect:/admin/admin";
    }

    @GetMapping("/admin/admin/{id}/delete")
    public String deleteAdmin(@PathVariable Integer id, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        adminService.deleteAdmin(id);
        return "redirect:/admin/admin";
    }

    @GetMapping("/admin/admin/{id}/edit")
    public String editAdminPage(@PathVariable Integer id, Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Admin admin = adminService.getAdminById(id);
        model.addAttribute("admin", admin);
        return "admin-admin-edit";
    }

    @PostMapping("/admin/admin/{id}/edit")
    public String editAdmin(@PathVariable Integer id,
                           @RequestParam String realName,
                           @RequestParam String phone,
                           @RequestParam Integer roleType,
                           @RequestParam Integer status,
                           @RequestParam(required = false) String password,
                           HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Admin admin = adminService.getAdminById(id);
        if (admin != null) {
            admin.setRealName(realName);
            admin.setPhone(phone);
            admin.setRoleType(roleType);
            admin.setStatus(status);
            if (password != null && !password.isEmpty()) {
                admin.setPassword(password);
            }
            adminService.updateAdmin(admin);
        }
        return "redirect:/admin/admin";
    }

    @GetMapping("/admin/admin/{id}/toggle-status")
    public String toggleAdminStatus(@PathVariable Integer id, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Admin admin = adminService.getAdminById(id);
        if (admin != null) {
            int newStatus = (admin.getStatus() == 1) ? 0 : 1;
            admin.setStatus(newStatus);
            adminService.updateAdmin(admin);
        }
        return "redirect:/admin/admin";
    }
}
