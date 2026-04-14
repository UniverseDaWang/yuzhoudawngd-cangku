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
public class WorkOrderController {

    @Autowired
    private WorkOrderService workOrderService;

    @Autowired
    private AnnouncementService announcementService;

    @Autowired
    private HouseService houseService;

    @GetMapping("/user/work-order")
    public String workOrderList(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        List<WorkOrder> workOrders = workOrderService.getWorkOrdersByUserId(user.getUserId());
        model.addAttribute("workOrders", workOrders);
        return "user-work-order";
    }

    @GetMapping("/user/work-order/create")
    public String createWorkOrderPage(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        List<House> houses = houseService.getHousesByUserId(user.getUserId());
        model.addAttribute("houses", houses);
        return "user-work-order-create";
    }

    @PostMapping("/user/work-order/create")
    public String createWorkOrder(@RequestParam Integer houseId,
                                  @RequestParam String title,
                                  @RequestParam String description,
                                  @RequestParam String type,
                                  @RequestParam Integer priority,
                                  @RequestParam String phone,
                                  HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        WorkOrder workOrder = new WorkOrder();
        workOrder.setUserId(user.getUserId());
        workOrder.setHouseId(houseId);
        workOrder.setTitle(title);
        workOrder.setDescription(description);
        workOrder.setType(type);
        workOrder.setPriority(priority);
        workOrder.setPhone(phone);
        workOrderService.createWorkOrder(workOrder);
        return "redirect:/user/work-order";
    }

    @GetMapping("/user/work-order/{id}")
    public String workOrderDetail(@PathVariable Integer id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        WorkOrder workOrder = workOrderService.getWorkOrderById(id);
        model.addAttribute("workOrder", workOrder);
        return "user-work-order-detail";
    }
}
