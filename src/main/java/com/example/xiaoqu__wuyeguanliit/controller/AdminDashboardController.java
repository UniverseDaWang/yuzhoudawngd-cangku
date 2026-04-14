package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.*;
import com.example.xiaoqu__wuyeguanliit.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class AdminDashboardController {

    @Autowired
    private WorkOrderService workOrderService;

    @Autowired
    private AnnouncementService announcementService;

    @Autowired
    private HouseService houseService;

    @Autowired
    private UserService userService;

    @GetMapping("/admin/home")
    public String home(Model model, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/login";
        }
        return "admin-dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model, HttpSession session) {
        try {
            Admin admin = (Admin) session.getAttribute("admin");
            if (admin == null) {
                System.out.println("Admin session is null, redirecting to login");
                return "redirect:/login";
            }
            
            System.out.println("Admin logged in: " + admin.getRealName());
            
            int pendingOrders = workOrderService.countByStatus("待处理");
            int processingOrders = workOrderService.countByStatus("处理中");
            int completedOrders = workOrderService.countByStatus("已完成");
            
            List<WorkOrder> recentOrders = workOrderService.getWorkOrdersByStatus("待处理");
            
            List<Announcement> announcements = announcementService.getAllAnnouncements();
            int totalUsers = userService.getUserCount();
            int totalHouses = houseService.getAllHouses().size();
            
            model.addAttribute("pendingOrders", pendingOrders);
            model.addAttribute("processingOrders", processingOrders);
            model.addAttribute("completedOrders", completedOrders);
            model.addAttribute("recentOrders", recentOrders);
            model.addAttribute("announcements", announcements);
            model.addAttribute("totalUsers", totalUsers);
            model.addAttribute("totalHouses", totalHouses);
            model.addAttribute("isSuperAdmin", admin.getIsSuperAdmin());
            
            System.out.println("Dashboard data loaded successfully");
            return "admin-dashboard";
        } catch (Exception e) {
            System.out.println("Error in dashboard: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/error";
        }
    }
}
