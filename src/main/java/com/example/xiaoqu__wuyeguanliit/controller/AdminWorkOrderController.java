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
public class AdminWorkOrderController {

    @Autowired
    private WorkOrderService workOrderService;

    @Autowired
    private AdminService adminService;

    @GetMapping("/admin/work-order")
    public String workOrderList(Model model, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/login";
        }
        List<WorkOrder> workOrders = workOrderService.getAllWorkOrders();
        List<Admin> admins = adminService.getAllAdmins();
        model.addAttribute("workOrders", workOrders);
        model.addAttribute("admins", admins);
        model.addAttribute("isSuperAdmin", admin.getIsSuperAdmin());
        return "admin-work-order";
    }

    @GetMapping("/admin/work-order/{id}")
    public String workOrderDetail(@PathVariable Integer id, Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        WorkOrder workOrder = workOrderService.getWorkOrderById(id);
        List<Admin> admins = adminService.getAllAdmins();
        model.addAttribute("workOrder", workOrder);
        model.addAttribute("admins", admins);
        
        if (workOrder.getAdminId() != null) {
            Admin handler = adminService.getAdminById(workOrder.getAdminId());
            if (handler != null) {
                model.addAttribute("handlerName", handler.getRealName());
            }
        }
        
        return "admin-work-order-detail";
    }

    @PostMapping("/admin/work-order/{id}/assign")
    public String assignWorkOrder(@PathVariable Integer id,
                                  @RequestParam Integer adminId,
                                  HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        if (adminId == null) {
            return "redirect:/admin/work-order";
        }
        WorkOrder workOrder = workOrderService.getWorkOrderById(id);
        workOrder.setAdminId(adminId);
        workOrder.setStatus("处理中");
        workOrder.setAssignTime(java.time.LocalDateTime.now());
        workOrderService.updateWorkOrder(workOrder);
        return "redirect:/admin/work-order";
    }

    @PostMapping("/admin/work-order/{id}/complete")
    public String completeWorkOrder(@PathVariable Integer id,
                                  @RequestParam(required = false) String feedback,
                                  HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        WorkOrder workOrder = workOrderService.getWorkOrderById(id);
        workOrder.setStatus("已完成");
        workOrder.setCompleteTime(java.time.LocalDateTime.now());
        workOrder.setFeedback(feedback != null ? feedback : "工单已处理完成");
        workOrderService.updateWorkOrder(workOrder);
        return "redirect:/admin/work-order";
    }

    @GetMapping("/admin/work-order/{id}/delete")
    public String deleteWorkOrder(@PathVariable Integer id, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        if (currentAdmin.getIsSuperAdmin() != 1) {
            return "redirect:/admin/work-order";
        }
        workOrderService.deleteWorkOrder(id);
        return "redirect:/admin/work-order";
    }
}
