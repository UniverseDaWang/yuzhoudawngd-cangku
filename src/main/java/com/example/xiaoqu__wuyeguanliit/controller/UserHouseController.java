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
public class UserHouseController {

    @Autowired
    private HouseService houseService;

    @GetMapping("/user/house")
    public String houseList(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        List<House> houses = houseService.getHousesByUserId(user.getUserId());
        model.addAttribute("houses", houses);
        return "user-house";
    }

    @GetMapping("/user/house/{id}")
    public String houseDetail(@PathVariable Integer id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        House house = houseService.getHouseById(id);
        if (house == null || !house.getUserId().equals(user.getUserId())) {
            return "redirect:/user/house";
        }
        
        model.addAttribute("house", house);
        return "user-house-detail";
    }
}
