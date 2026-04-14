package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.FeeSetting;
import com.example.xiaoqu__wuyeguanliit.service.FeeSettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class FeeSettingController {

    @Autowired
    private FeeSettingService feeSettingService;

    @GetMapping("/admin/fee-setting")
    public String feeSettingList(Model model, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/login";
        }
        if (admin.getIsSuperAdmin() == null || admin.getIsSuperAdmin() != 1) {
            return "redirect:/admin/dashboard";
        }
        List<FeeSetting> feeSettings = feeSettingService.getAllFeeSettings();
        model.addAttribute("feeSettings", feeSettings);
        return "admin-fee-setting";
    }

    @GetMapping("/admin/fee-setting/{id}/edit")
    public String feeSettingEdit(@PathVariable Integer id, Model model, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/login";
        }
        if (admin.getIsSuperAdmin() == null || admin.getIsSuperAdmin() != 1) {
            return "redirect:/admin/dashboard";
        }
        FeeSetting feeSetting = feeSettingService.getFeeSettingById(id);
        if (feeSetting == null) {
            return "redirect:/admin/fee-setting";
        }
        model.addAttribute("feeSetting", feeSetting);
        return "admin-fee-setting-edit";
    }

    @PostMapping("/admin/fee-setting/{id}/edit")
    public String feeSettingUpdate(@PathVariable Integer id,
                                   @RequestParam String feeType,
                                   @RequestParam String feeName,
                                   @RequestParam java.math.BigDecimal unitPrice,
                                   @RequestParam Integer isFixed,
                                   @RequestParam Integer status,
                                   HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/login";
        }
        if (admin.getIsSuperAdmin() == null || admin.getIsSuperAdmin() != 1) {
            return "redirect:/admin/dashboard";
        }
        FeeSetting feeSetting = feeSettingService.getFeeSettingById(id);
        if (feeSetting != null) {
            feeSetting.setUnitPrice(unitPrice);
            feeSetting.setIsFixed(isFixed);
            feeSetting.setStatus(status);
            feeSettingService.updateFeeSetting(feeSetting);
        }
        return "redirect:/admin/fee-setting";
    }
}
