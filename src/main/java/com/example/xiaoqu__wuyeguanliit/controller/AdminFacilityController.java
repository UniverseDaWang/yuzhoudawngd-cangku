package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.Facility;
import com.example.xiaoqu__wuyeguanliit.service.FacilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Controller
public class AdminFacilityController {

    @Autowired
    private FacilityService facilityService;

    @GetMapping("/admin/facility")
    public String facilityList(@RequestParam(required = false) String keyword,
                              @RequestParam(required = false) String status,
                              Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        List<Facility> facilities;
        if (keyword != null && !keyword.trim().isEmpty()) {
            facilities = facilityService.searchFacilities(keyword);
        } else if (status != null && !status.trim().isEmpty()) {
            facilities = facilityService.getFacilitiesByStatus(status);
        } else {
            facilities = facilityService.getAllFacilities();
        }
        model.addAttribute("facilities", facilities);
        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);
        return "admin-facility";
    }

    @GetMapping("/admin/facility/create")
    public String createPage(Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        return "admin-facility-create";
    }

    @PostMapping("/admin/facility/create")
    public String createFacility(@RequestParam String facilityName,
                                 @RequestParam(required = false) String location,
                                 @RequestParam(required = false, defaultValue = "正常") String status,
                                 @RequestParam(required = false) String description,
                                 @RequestParam("photoFile") MultipartFile photoFile,
                                 @RequestParam(required = false) String type,
                                 HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Facility facility = new Facility();
        facility.setFacilityCode(generateFacilityCode());
        facility.setFacilityName(facilityName);
        facility.setLocation(location);
        facility.setStatus(status);
        facility.setDescription(description);
        facility.setType(type);
        facility.setFacilityType(type);
        
        if (photoFile != null && !photoFile.isEmpty()) {
            String photoPath = savePhoto(photoFile);
            facility.setPhoto(photoPath);
        }
        
        facilityService.createFacility(facility);
        return "redirect:/admin/facility";
    }

    @GetMapping("/admin/facility/{id}/edit")
    public String editPage(@PathVariable Integer id, Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Facility facility = facilityService.getFacilityById(id);
        if (facility == null) {
            return "redirect:/admin/facility";
        }
        model.addAttribute("facility", facility);
        return "admin-facility-edit";
    }

    @PostMapping("/admin/facility/{id}/edit")
    public String editFacility(@PathVariable Integer id,
                              @RequestParam String facilityName,
                              @RequestParam(required = false) String location,
                              @RequestParam(required = false, defaultValue = "正常") String status,
                              @RequestParam(required = false) String description,
                              @RequestParam("photoFile") MultipartFile photoFile,
                              @RequestParam(required = false) String type,
                              HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        Facility existing = facilityService.getFacilityById(id);
        if (existing == null) {
            return "redirect:/admin/facility";
        }
        existing.setFacilityName(facilityName);
        existing.setLocation(location);
        existing.setStatus(status);
        existing.setDescription(description);
        existing.setType(type);
        
        if (photoFile != null && !photoFile.isEmpty()) {
            String photoPath = savePhoto(photoFile);
            existing.setPhoto(photoPath);
        }
        
        facilityService.updateFacility(existing);
        return "redirect:/admin/facility";
    }

    @GetMapping("/admin/facility/{id}/delete")
    public String deleteFacility(@PathVariable Integer id, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        facilityService.deleteFacility(id);
        return "redirect:/admin/facility";
    }

    private String generateFacilityCode() {
        return "FAC" + System.currentTimeMillis();
    }
    
    private String savePhoto(MultipartFile photoFile) {
        if (photoFile == null || photoFile.isEmpty()) {
            return null;
        }
        String uploadDir = System.getProperty("user.dir") + "/uploads/facility/";
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        String originalFilename = photoFile.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFilename = UUID.randomUUID().toString() + extension;
        try {
            photoFile.transferTo(new File(uploadDir + newFilename));
            return "/uploads/facility/" + newFilename;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
