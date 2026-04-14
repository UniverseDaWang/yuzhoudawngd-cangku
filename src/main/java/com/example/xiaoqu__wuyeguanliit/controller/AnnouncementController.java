package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.*;
import com.example.xiaoqu__wuyeguanliit.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    @Autowired
    private AnnounceReadService announceReadService;

    @GetMapping("/user/announcement")
    public String announcementList(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        List<Announcement> announcements = announcementService.getAllAnnouncements();
        Map<Integer, Boolean> readStatusMap = new HashMap<>();
        for (Announcement announcement : announcements) {
            readStatusMap.put(announcement.getAnnounceId(), announceReadService.isRead(user.getUserId(), announcement.getAnnounceId()));
        }
        model.addAttribute("announcements", announcements);
        model.addAttribute("readStatusMap", readStatusMap);
        return "user-announcement";
    }

    @GetMapping("/user/announcement/{id}")
    public String announcementDetail(@PathVariable Integer id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        Announcement announcement = announcementService.getAnnouncementById(id);
        if (announcement != null) {
            announceReadService.markAsRead(user.getUserId(), id);
            Integer currentCount = announcement.getViewCount();
            announcement.setViewCount(currentCount != null ? currentCount + 1 : 1);
            announcementService.updateAnnouncement(announcement);
        }
        model.addAttribute("announcement", announcement);
        return "user-announcement-detail";
    }
}
