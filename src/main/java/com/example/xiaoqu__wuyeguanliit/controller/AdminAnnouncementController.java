package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.Announcement;
import com.example.xiaoqu__wuyeguanliit.service.AnnouncementService;
import com.example.xiaoqu__wuyeguanliit.service.AnnounceReadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;

@Controller
public class AdminAnnouncementController {

    @Autowired
    private AnnouncementService announcementService;
    
    @Autowired
    private AnnounceReadService announceReadService;

    @GetMapping("/admin/announcement")
    public String announcementList(@RequestParam(required = false) String keyword,
                                   Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            model.addAttribute("announcements", announcementService.searchAnnouncements(keyword));
        } else {
            model.addAttribute("announcements", announcementService.getAllAnnouncements());
        }
        model.addAttribute("keyword", keyword);
        return "admin-announcement";
    }

    @GetMapping("/admin/announcement/create")
    public String createPage(Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        return "admin-announcement-create";
    }

    @PostMapping("/admin/announcement/create")
    public String createAnnouncement(@RequestParam String title,
                                    @RequestParam String content,
                                    @RequestParam(required = false, defaultValue = "1") Integer priority,
                                    @RequestParam(required = false, defaultValue = "全体业主") String targetType,
                                    HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Announcement announcement = new Announcement();
        announcement.setTitle(title);
        announcement.setContent(content);
        announcement.setPriority(priority);
        announcement.setTargetType(targetType);
        announcement.setAdminId(currentAdmin.getAdminId());
        announcement.setPublishTime(LocalDateTime.now());
        announcement.setViewCount(0);
        announcementService.createAnnouncement(announcement);
        return "redirect:/admin/announcement";
    }

    @GetMapping("/admin/announcement/{id}/edit")
    public String editPage(@PathVariable Integer id, Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Announcement announcement = announcementService.getAnnouncementById(id);
        if (announcement == null) {
            return "redirect:/admin/announcement";
        }
        model.addAttribute("announcement", announcement);
        return "admin-announcement-edit";
    }

    @PostMapping("/admin/announcement/{id}/edit")
    public String editAnnouncement(@PathVariable Integer id,
                                  @RequestParam String title,
                                  @RequestParam String content,
                                  @RequestParam(required = false, defaultValue = "1") Integer priority,
                                  @RequestParam(required = false, defaultValue = "全体业主") String targetType,
                                  HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Announcement existing = announcementService.getAnnouncementById(id);
        if (existing == null) {
            return "redirect:/admin/announcement";
        }
        existing.setTitle(title);
        existing.setContent(content);
        existing.setPriority(priority);
        existing.setTargetType(targetType);
        announcementService.updateAnnouncement(existing);
        return "redirect:/admin/announcement";
    }

    @GetMapping("/admin/announcement/{id}/delete")
    public String deleteAnnouncement(@PathVariable Integer id, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        announceReadService.deleteByAnnounceId(id);
        announcementService.deleteAnnouncement(id);
        return "redirect:/admin/announcement";
    }
}
