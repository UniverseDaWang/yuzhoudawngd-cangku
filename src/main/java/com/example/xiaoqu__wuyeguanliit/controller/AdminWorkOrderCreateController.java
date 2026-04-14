package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.entity.WorkOrder;
import com.example.xiaoqu__wuyeguanliit.service.UserService;
import com.example.xiaoqu__wuyeguanliit.service.WorkOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class AdminWorkOrderCreateController {

    @Autowired
    private WorkOrderService workOrderService;

    @Autowired
    private UserService userService;

    @GetMapping("/admin/work-order/create")
    public String createPage(Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "admin-work-order-create";
    }

    @PostMapping("/admin/work-order/create")
    public String createWorkOrder(@RequestParam Integer userId,
                                  @RequestParam(required = false) Integer houseId,
                                  @RequestParam String title,
                                  @RequestParam String description,
                                  @RequestParam String type,
                                  @RequestParam(required = false, defaultValue = "1") Integer priority,
                                  @RequestParam(required = false) String phone,
                                  @RequestParam(required = false) Integer assignAdminId,
                                  HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        WorkOrder workOrder = new WorkOrder();
        workOrder.setOrderNo(generateOrderNo());
        workOrder.setUserId(userId);
        workOrder.setHouseId(houseId != null ? houseId : 0);
        workOrder.setTitle(title);
        workOrder.setDescription(description);
        workOrder.setType(type);
        workOrder.setPriority(priority);
        workOrder.setPhone(phone);
        workOrder.setStatus(assignAdminId != null ? "处理中" : "待处理");
        workOrder.setSubmitTime(LocalDateTime.now());
        if (assignAdminId != null) {
            workOrder.setAdminId(assignAdminId);
            workOrder.setAssignTime(LocalDateTime.now());
        }
        workOrderService.createWorkOrder(workOrder);
        return "redirect:/admin/work-order";
    }

    private String generateOrderNo() {
        return "WO" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }
}
