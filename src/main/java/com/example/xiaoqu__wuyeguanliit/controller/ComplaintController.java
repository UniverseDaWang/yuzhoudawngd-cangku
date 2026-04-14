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
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @GetMapping("/user/complaint")
    public String complaintList(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        List<Complaint> complaints = complaintService.getComplaintsByUserId(user.getUserId());
        model.addAttribute("complaints", complaints);
        return "user-complaint";
    }

    @GetMapping("/user/complaint/create")
    public String createComplaintPage(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        return "user-complaint-create";
    }

    @PostMapping("/user/complaint/create")
    public String createComplaint(@RequestParam String title,
                                  @RequestParam String content,
                                  @RequestParam String type,
                                  HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        Complaint complaint = new Complaint();
        complaint.setUserId(user.getUserId());
        complaint.setTitle(title);
        complaint.setContent(content);
        complaint.setType(type);
        complaintService.createComplaint(complaint);
        return "redirect:/user/complaint";
    }

    @GetMapping("/user/complaint/{id}")
    public String complaintDetail(@PathVariable Integer id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        Complaint complaint = complaintService.getComplaintById(id);
        model.addAttribute("complaint", complaint);
        return "user-complaint-detail";
    }
}
