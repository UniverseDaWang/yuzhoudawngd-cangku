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
public class UserDashboardController {

    @Autowired
    private WorkOrderService workOrderService;

    @Autowired
    private AnnouncementService announcementService;

    @Autowired
    private AnnounceReadService announceReadService;

    @Autowired
    private HouseService houseService;

    @Autowired
    private BillService billService;

    @GetMapping("/user/home")
    public String userHome(Model model, HttpSession session) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                System.out.println("User session is null, redirecting to login");
                return "redirect:/login";
            }
            
            System.out.println("User logged in: " + user.getRealName());
            
            int unpaidBills = billService.countByUserIdAndStatus(user.getUserId(), "unpaid");
            int totalAnnouncements = announcementService.getAllAnnouncements().size();
            int readAnnouncements = announceReadService.getReadCountByUserId(user.getUserId());
            int unreadAnnouncements = totalAnnouncements - readAnnouncements;
            int myHouses = houseService.getHousesByUserId(user.getUserId()).size();
            
            model.addAttribute("unpaidBills", unpaidBills);
            model.addAttribute("unreadAnnouncements", unreadAnnouncements);
            model.addAttribute("myHouses", myHouses);
            
            System.out.println("User dashboard data loaded successfully");
            return "user-home";
        } catch (Exception e) {
            System.out.println("Error in user home: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/error";
        }
    }
}
