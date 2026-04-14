package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.House;
import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.service.HouseService;
import com.example.xiaoqu__wuyeguanliit.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Controller
public class AdminHouseController {

    @Autowired
    private HouseService houseService;

    @Autowired
    private UserService userService;

    @GetMapping("/admin/house")
    public String houseList(@RequestParam(required = false) String keyword,
                           @RequestParam(required = false) String ownerName,
                           Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        List<House> houses;
        if (ownerName != null && !ownerName.trim().isEmpty()) {
            houses = houseService.searchHousesByOwnerName(ownerName);
        } else if (keyword != null && !keyword.trim().isEmpty()) {
            houses = houseService.searchHouses(keyword);
        } else {
            houses = houseService.getAllHouses();
        }
        List<User> users = userService.getAllUsers();
        model.addAttribute("houses", houses);
        model.addAttribute("users", users);
        model.addAttribute("keyword", keyword);
        model.addAttribute("ownerName", ownerName);
        return "admin-house";
    }

    @GetMapping("/admin/house/user/{userId}")
    @ResponseBody
    public List<House> getHousesByUserId(@PathVariable Integer userId) {
        return houseService.getHousesByUserId(userId);
    }

    @GetMapping("/admin/house/create")
    public String createHousePage(Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "admin-house-create";
    }

    @PostMapping("/admin/house/create")
    public String createHouse(@RequestParam String buildingNo,
                              @RequestParam String unitNo,
                              @RequestParam String roomNo,
                              @RequestParam BigDecimal area,
                              @RequestParam String houseType,
                              @RequestParam(required = false) Integer userId,
                              @RequestParam("photoFile") MultipartFile photoFile,
                              HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        House house = new House();
        house.setBuildingNo(buildingNo);
        house.setUnitNo(unitNo);
        house.setRoomNo(roomNo);
        house.setArea(area);
        house.setHouseType(houseType);
        house.setUserId(userId);
        house.setStatus(0);
        
        if (photoFile != null && !photoFile.isEmpty()) {
            String photoPath = savePhoto(photoFile);
            house.setPhoto(photoPath);
        }
        
        houseService.createHouse(house);
        return "redirect:/admin/house";
    }

    @GetMapping("/admin/house/{id}/edit")
    public String editHousePage(@PathVariable Integer id, Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        House house = houseService.getHouseById(id);
        if (house == null) {
            return "redirect:/admin/house";
        }
        List<User> users = userService.getAllUsers();
        model.addAttribute("house", house);
        model.addAttribute("users", users);
        return "admin-house-edit";
    }

    @PostMapping("/admin/house/{id}/edit")
    public String editHouse(@PathVariable Integer id,
                           @RequestParam String buildingNo,
                           @RequestParam String unitNo,
                           @RequestParam String roomNo,
                           @RequestParam BigDecimal area,
                           @RequestParam String houseType,
                           @RequestParam(required = false) Integer userId,
                           @RequestParam Integer status,
                           @RequestParam("photoFile") MultipartFile photoFile,
                           HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        House existingHouse = houseService.getHouseById(id);
        if (existingHouse == null) {
            return "redirect:/admin/house";
        }
        existingHouse.setBuildingNo(buildingNo);
        existingHouse.setUnitNo(unitNo);
        existingHouse.setRoomNo(roomNo);
        existingHouse.setArea(area);
        existingHouse.setHouseType(houseType);
        existingHouse.setUserId(userId);
        existingHouse.setStatus(status);
        
        if (photoFile != null && !photoFile.isEmpty()) {
            String photoPath = savePhoto(photoFile);
            existingHouse.setPhoto(photoPath);
        }
        
        houseService.updateHouse(existingHouse);
        return "redirect:/admin/house";
    }

    @GetMapping("/admin/house/{id}/delete")
    public String deleteHouse(@PathVariable Integer id, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        if (currentAdmin.getIsSuperAdmin() == null || currentAdmin.getIsSuperAdmin() != 1) {
            return "redirect:/admin/house";
        }
        houseService.deleteHouse(id);
        return "redirect:/admin/house";
    }
    
    private String savePhoto(MultipartFile photoFile) {
        if (photoFile == null || photoFile.isEmpty()) {
            return null;
        }
        String uploadDir = System.getProperty("user.dir") + "/uploads/house/";
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        String originalFilename = photoFile.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFilename = UUID.randomUUID().toString() + extension;
        try {
            photoFile.transferTo(new File(uploadDir + newFilename));
            return "/uploads/house/" + newFilename;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
