package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.*;
import com.example.xiaoqu__wuyeguanliit.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserApiController {

    @Autowired
    private WorkOrderService workOrderService;

    @Autowired
    private HouseService houseService;

    @Autowired
    private BillService billService;

    @Autowired
    private AnnouncementService announcementService;

    @Autowired
    private ComplaintService complaintService;

    @GetMapping("/work-orders")
    public List<WorkOrder> getWorkOrders(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return new ArrayList<>();
        }
        return workOrderService.getWorkOrdersByUserId(user.getUserId());
    }

    @GetMapping("/houses")
    public List<House> getHouses(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return new ArrayList<>();
        }
        return houseService.getHousesByUserId(user.getUserId());
    }

    @GetMapping("/complaints")
    public List<Complaint> getComplaints(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return new ArrayList<>();
        }
        return complaintService.getComplaintsByUserId(user.getUserId());
    }

    @GetMapping("/stats")
    public Map<String, Object> getStats(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            Map<String, Object> stats = new HashMap<>();
            stats.put("pendingOrders", 0);
            stats.put("unpaidBills", 0);
            stats.put("unreadAnnouncements", 0);
            stats.put("myHouses", 0);
            return stats;
        }

        Map<String, Object> stats = new HashMap<>();
        stats.put("pendingOrders", workOrderService.countByUserIdAndStatus(user.getUserId(), "待处理"));
        stats.put("unpaidBills", billService.countByUserIdAndStatus(user.getUserId(), "unpaid"));
        stats.put("unreadAnnouncements", announcementService.getAllAnnouncements().size());
        stats.put("myHouses", houseService.getHousesByUserId(user.getUserId()).size());
        return stats;
    }
}
