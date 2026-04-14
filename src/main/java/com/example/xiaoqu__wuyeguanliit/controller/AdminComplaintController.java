package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.Complaint;
import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.service.ComplaintService;
import com.example.xiaoqu__wuyeguanliit.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class AdminComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @Autowired
    private UserService userService;

    @GetMapping("/admin/complaint")
    public String complaintList(@RequestParam(required = false) String keyword,
                               @RequestParam(required = false) String status,
                               Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        List<Complaint> complaints;
        if (keyword != null && !keyword.trim().isEmpty()) {
            complaints = complaintService.searchComplaints(keyword);
        } else if (status != null && !status.trim().isEmpty()) {
            complaints = complaintService.getComplaintsByStatus(status);
        } else {
            complaints = complaintService.getAllComplaints();
        }
        List<User> users = userService.getAllUsers();
        model.addAttribute("complaints", complaints);
        model.addAttribute("users", users);
        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);
        return "admin-complaint";
    }

    @GetMapping("/admin/complaint/{id}/reply")
    public String replyPage(@PathVariable Integer id, Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Complaint complaint = complaintService.getComplaintById(id);
        if (complaint == null) {
            return "redirect:/admin/complaint";
        }
        model.addAttribute("complaint", complaint);
        return "admin-complaint-reply";
    }

    @PostMapping("/admin/complaint/{id}/reply")
    public String replyComplaint(@PathVariable Integer id,
                                @RequestParam String replyContent,
                                HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Complaint complaint = complaintService.getComplaintById(id);
        if (complaint == null) {
            return "redirect:/admin/complaint";
        }
        complaint.setAdminId(currentAdmin.getAdminId());
        complaint.setStatus("已回复");
        complaint.setReplyContent(replyContent);
        complaint.setReplyTime(LocalDateTime.now());
        complaintService.updateComplaint(complaint);
        return "redirect:/admin/complaint";
    }

    @GetMapping("/admin/complaint/{id}/delete")
    public String deleteComplaint(@PathVariable Integer id, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        if (currentAdmin.getIsSuperAdmin() == null || currentAdmin.getIsSuperAdmin() != 1) {
            return "redirect:/admin/complaint";
        }
        complaintService.deleteComplaint(id);
        return "redirect:/admin/complaint";
    }
}
