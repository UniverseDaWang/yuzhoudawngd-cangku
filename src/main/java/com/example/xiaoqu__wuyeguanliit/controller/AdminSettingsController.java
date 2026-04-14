package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.SystemConfig;
import com.example.xiaoqu__wuyeguanliit.service.SystemConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class AdminSettingsController {

    @Autowired
    private SystemConfigService systemConfigService;

    @GetMapping("/admin/settings")
    public String settingsPage(@RequestParam(required = false) String type,
                               Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        List<SystemConfig> configs;
        if (type != null && !type.trim().isEmpty()) {
            configs = systemConfigService.getConfigsByType(type);
        } else {
            configs = systemConfigService.getAllConfigs();
        }
        model.addAttribute("configs", configs);
        model.addAttribute("type", type);
        model.addAttribute("isSuperAdmin", currentAdmin.getIsSuperAdmin());
        return "admin-settings";
    }

    @GetMapping("/admin/settings/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        SystemConfig config = systemConfigService.getConfigById(id);
        if (config == null) {
            return "redirect:/admin/settings";
        }
        model.addAttribute("config", config);
        return "admin-settings-edit";
    }

    @PostMapping("/admin/settings/edit/{id}")
    public String updateConfig(@PathVariable Integer id,
                              @RequestParam String configValue,
                              @RequestParam(required = false) String description,
                              HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        SystemConfig config = systemConfigService.getConfigById(id);
        if (config == null) {
            return "redirect:/admin/settings";
        }
        config.setConfigValue(configValue);
        if (description != null) {
            config.setDescription(description);
        }
        systemConfigService.updateConfig(config);
        return "redirect:/admin/settings";
    }
}
