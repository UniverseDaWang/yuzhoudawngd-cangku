package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.entity.Bill;
import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.entity.FeeSetting;
import com.example.xiaoqu__wuyeguanliit.entity.House;
import com.example.xiaoqu__wuyeguanliit.service.BillService;
import com.example.xiaoqu__wuyeguanliit.service.UserService;
import com.example.xiaoqu__wuyeguanliit.service.FeeSettingService;
import com.example.xiaoqu__wuyeguanliit.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class AdminBillController {

    @Autowired
    private BillService billService;

    @Autowired
    private UserService userService;

    @Autowired
    private FeeSettingService feeSettingService;

    @Autowired
    private HouseService houseService;

    @GetMapping("/admin/bill")
    public String billList(@RequestParam(required = false) String keyword,
                         @RequestParam(required = false) String status,
                         @RequestParam(defaultValue = "1") int page,
                         Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        
        int pageSize = 10;
        Map<String, Object> pageResult = billService.getBillsByPage(page, pageSize, keyword, status);
        
        List<User> users = userService.getAllUsers();
        model.addAttribute("bills", pageResult.get("bills"));
        model.addAttribute("currentPage", pageResult.get("currentPage"));
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("total", pageResult.get("total"));
        model.addAttribute("totalPages", pageResult.get("totalPages"));
        model.addAttribute("users", users);
        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);
        return "admin-bill";
    }

    @GetMapping("/admin/bill/create")
    public String createPage(Model model, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        List<User> users = userService.getAllUsers();
        List<FeeSetting> feeSettings = feeSettingService.getAllFeeSettings();
        List<House> houses = houseService.getAllHouses();
        model.addAttribute("users", users);
        model.addAttribute("feeSettings", feeSettings);
        model.addAttribute("houses", houses);
        return "admin-bill-create";
    }

    @PostMapping("/admin/bill/create")
    public String createBill(@RequestParam Integer userId,
                            @RequestParam(required = false) Integer houseId,
                            @RequestParam List<String> billTypes,
                            @RequestParam(required = false) Double waterQuantity,
                            @RequestParam(required = false) Double electricityQuantity,
                            @RequestParam(required = false, defaultValue = "1个月") String billPeriod,
                            @RequestParam(required = false) String dueDate,
                            @RequestParam(required = false) Double manualAmount,
                            HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }

        Double calculatedAmount = manualAmount;
        if (calculatedAmount == null) {
            BigDecimal area = null;
            if (houseId != null) {
                House house = houseService.getHouseById(houseId);
                if (house != null && house.getArea() != null) {
                    area = house.getArea();
                }
            }
            
            BigDecimal totalAmount = BigDecimal.ZERO;
            for (String billType : billTypes) {
                BigDecimal qty = null;
                if ("water".equals(billType) && waterQuantity != null) {
                    qty = BigDecimal.valueOf(waterQuantity);
                } else if ("electricity".equals(billType) && electricityQuantity != null) {
                    qty = BigDecimal.valueOf(electricityQuantity);
                }
                
                BigDecimal calculated = feeSettingService.calculateAmount(billType, qty, area);
                totalAmount = totalAmount.add(calculated);
            }
            calculatedAmount = totalAmount.doubleValue();
        }

        List<String> billTypeNames = new java.util.ArrayList<>();
        for (String billType : billTypes) {
            FeeSetting feeSetting = feeSettingService.getFeeSettingByFeeType(billType);
            if (feeSetting != null) {
                billTypeNames.add(feeSetting.getFeeName());
            } else {
                billTypeNames.add(billType);
            }
        }

        Bill bill = new Bill();
        bill.setBillNo(generateBillNo());
        bill.setUserId(userId);
        bill.setHouseId(houseId);
        bill.setBillType(String.join("、", billTypeNames));
        bill.setAmount(calculatedAmount);
        bill.setStatus("unpaid");
        bill.setBillPeriod(billPeriod);
        if (dueDate != null && !dueDate.isEmpty()) {
            bill.setDueDate(LocalDate.parse(dueDate));
        } else {
            bill.setDueDate(LocalDate.now().plusMonths(1));
        }
        billService.createBill(bill);
        return "redirect:/admin/bill";
    }

    @GetMapping("/admin/bill/{id}/delete")
    public String deleteBill(@PathVariable Integer id, HttpSession session) {
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            return "redirect:/login";
        }
        billService.deleteBill(id);
        return "redirect:/admin/bill";
    }

    @PostMapping("/admin/bill/batch-pay")
    @ResponseBody
    public Map<String, Object> batchPay(@RequestBody List<Integer> billIds, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        Admin currentAdmin = (Admin) session.getAttribute("admin");
        if (currentAdmin == null) {
            result.put("success", false);
            result.put("message", "请先登录");
            return result;
        }

        try {
            for (Integer billId : billIds) {
                Bill bill = billService.getBillById(billId);
                if (bill != null && "unpaid".equals(bill.getStatus())) {
                    bill.setStatus("paid");
                    bill.setPayTime(LocalDateTime.now());
                    bill.setPayMethod("线下支付");
                    billService.updateBill(bill);
                }
            }
            result.put("success", true);
            result.put("message", "缴费成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "缴费失败: " + e.getMessage());
        }
        return result;
    }

    private String generateBillNo() {
        return "BILL" + System.currentTimeMillis();
    }
}
