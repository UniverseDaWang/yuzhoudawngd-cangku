package com.example.xiaoqu__wuyeguanliit.controller;

import com.example.xiaoqu__wuyeguanliit.entity.Bill;
import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class PaymentHistoryController {

    @Autowired
    private BillService billService;

    @GetMapping("/user/payment-history")
    public String paymentHistory(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        return "user-payment-history";
    }

    @GetMapping("/api/user/bills")
    @ResponseBody
    public Map<String, Object> getUserBills(HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                result.put("success", false);
                result.put("message", "用户未登录");
                return result;
            }

            List<Bill> bills = billService.getBillsByUserId(user.getUserId());

            List<Map<String, Object>> billList = bills.stream().map(bill -> {
                Map<String, Object> item = new HashMap<>();
                item.put("id", bill.getBillId());
                item.put("billNo", bill.getBillNo());
                item.put("billType", bill.getBillType());
                item.put("amount", bill.getAmount());
                item.put("billPeriod", bill.getBillPeriod());
                item.put("status", bill.getStatus());
                return item;
            }).collect(Collectors.toList());

            result.put("success", true);
            result.put("bills", billList);

        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }

        return result;
    }
}