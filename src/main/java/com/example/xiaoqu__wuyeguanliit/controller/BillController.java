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
public class BillController {

    @Autowired
    private BillService billService;

    @GetMapping("/user/bill")
    public String billList(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        List<Bill> bills = billService.getBillsByUserId(user.getUserId());
        model.addAttribute("bills", bills);
        return "user-bill";
    }

    @GetMapping("/user/bill/{id}")
    public String billDetail(@PathVariable Integer id, Model model, HttpSession session) {
        System.out.println("=== Bill Detail Request ===");
        System.out.println("Bill ID: " + id);
        
        User user = (User) session.getAttribute("user");
        System.out.println("User: " + user);
        
        if (user == null) {
            System.out.println("User is null, redirecting to login");
            return "redirect:/login";
        }
        
        System.out.println("User ID: " + user.getUserId());
        
        Bill bill = billService.getBillById(id);
        System.out.println("Bill: " + bill);
        
        if (bill == null) {
            System.out.println("Bill is null, redirecting to bill list");
            return "redirect:/user/bill";
        }
        
        System.out.println("Bill User ID: " + bill.getUserId());
        
        if (!bill.getUserId().equals(user.getUserId())) {
            System.out.println("User ID mismatch, redirecting to bill list");
            return "redirect:/user/bill";
        }
        
        System.out.println("Adding bill to model");
        model.addAttribute("bill", bill);
        
        System.out.println("Returning user-bill-detail");
        return "user-bill-detail";
    }

    @PostMapping("/user/bill/pay")
    @ResponseBody
    public java.util.Map<String, Object> doPayBill(@RequestParam Integer billId, 
                                                @RequestParam String paymentMethod, 
                                                HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            java.util.Map<String, Object> map = new java.util.HashMap<>();
            map.put("success", false);
            map.put("message", "用户未登录");
            return map;
        }
        
        Bill bill = billService.getBillById(billId);
        if (bill == null || !bill.getUserId().equals(user.getUserId())) {
            java.util.Map<String, Object> map = new java.util.HashMap<>();
            map.put("success", false);
            map.put("message", "账单不存在或无权限");
            return map;
        }
        
        try {
            Thread.sleep(1000);
            billService.updateBillStatus(billId, "paid");
            
            java.util.Map<String, Object> map = new java.util.HashMap<>();
            map.put("success", true);
            map.put("message", "支付成功");
            return map;
        } catch (Exception e) {
            java.util.Map<String, Object> map = new java.util.HashMap<>();
            map.put("success", false);
            map.put("message", "支付失败：" + e.getMessage());
            return map;
        }
    }
}