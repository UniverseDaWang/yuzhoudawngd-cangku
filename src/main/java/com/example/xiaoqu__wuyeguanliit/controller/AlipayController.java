package com.example.xiaoqu__wuyeguanliit.controller;

import com.alipay.api.response.AlipayTradeQueryResponse;
import com.example.xiaoqu__wuyeguanliit.entity.Bill;
import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.service.AlipayService;
import com.example.xiaoqu__wuyeguanliit.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Controller
public class AlipayController {

    @Autowired
    private AlipayService alipayService;

    @Autowired
    private BillService billService;

    @GetMapping("/user/bill/{id}/pay")
    public String payBill(@PathVariable Integer id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        Bill bill = billService.getBillById(id);
        if (bill == null || !bill.getUserId().equals(user.getUserId())) {
            return "redirect:/user/payment-history";
        }
        model.addAttribute("bill", bill);
        return "user-payment";
    }

    @GetMapping("/payment/alipay/page")
    public void alipayPayPage(@RequestParam Integer billId,
                               HttpSession session,
                               HttpServletResponse response) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                response.setContentType("text/html;charset=utf-8");
                response.getWriter().write("<script>alert('请先登录');location.href='/login';</script>");
                return;
            }

            Bill bill = billService.getBillById(billId);
            if (bill == null) {
                response.setContentType("text/html;charset=utf-8");
                response.getWriter().write("<script>alert('账单不存在');location.href='/user/bill';</script>");
                return;
            }

            if (!bill.getUserId().equals(user.getUserId())) {
                response.setContentType("text/html;charset=utf-8");
                response.getWriter().write("<script>alert('无权支付该账单');location.href='/user/bill';</script>");
                return;
            }

            String subject = bill.getBillType() + " - " + bill.getBillPeriod();
            String paymentForm = alipayService.createPaymentQRCode(
                billId,
                bill.getBillNo(),
                new BigDecimal(bill.getAmount()),
                subject
            );

            response.setContentType("text/html;charset=utf-8");
            response.getWriter().write(paymentForm);

        } catch (Exception e) {
            try {
                response.setContentType("text/html;charset=utf-8");
                response.getWriter().write("<script>alert('支付创建失败');location.href='/user/bill';</script>");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    @PostMapping("/payment/alipay/create")
    @ResponseBody
    public Map<String, Object> createAlipayPayment(@RequestParam Integer billId,
                                                   HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                result.put("success", false);
                result.put("message", "用户未登录");
                return result;
            }

            Bill bill = billService.getBillById(billId);
            if (bill == null) {
                result.put("success", false);
                result.put("message", "账单不存在");
                return result;
            }

            if (!bill.getUserId().equals(user.getUserId())) {
                result.put("success", false);
                result.put("message", "无权支付该账单");
                return result;
            }

            String subject = bill.getBillType() + " - " + bill.getBillPeriod();
            String paymentForm = alipayService.createPaymentQRCode(
                billId,
                bill.getBillNo(),
                new BigDecimal(bill.getAmount()),
                subject
            );

            result.put("success", true);
            result.put("paymentForm", paymentForm);
            result.put("billNo", bill.getBillNo());

        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }

        return result;
    }

    @GetMapping("/payment/alipay/return")
    public String alipayReturn(HttpServletRequest request, Model model) {
        try {
            Map<String, String> params = new HashMap<>();
            Map<String, String[]> requestParams = request.getParameterMap();

            for (String name : requestParams.keySet()) {
                String[] values = requestParams.get(name);
                String valueStr = "";
                for (int i = 0; i < values.length; i++) {
                    valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
                }
                params.put(name, valueStr);
            }

            String outTradeNo = params.get("out_trade_no");
            String tradeStatus = params.get("trade_status");

            System.out.println("支付宝返回，订单号：" + outTradeNo + "，状态：" + tradeStatus);

            if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
                Bill bill = billService.getBillByBillNo(outTradeNo);
                if (bill != null) {
                    bill.setStatus("paid");
                    billService.updateBill(bill);
                    System.out.println("订单状态已更新为已支付：" + outTradeNo);
                }
                model.addAttribute("message", "支付成功！");
                return "user-payment-success";
            } else {
                model.addAttribute("message", "支付状态：" + tradeStatus);
                return "redirect:/user/payment-history";
            }
        } catch (Exception e) {
            System.out.println("支付宝返回处理异常：" + e.getMessage());
            return "redirect:/user/payment-history";
        }
    }

    @PostMapping("/payment/alipay/notify")
    @ResponseBody
    public String alipayNotify(HttpServletRequest request) {
        try {
            Map<String, String> params = new HashMap<>();
            Map<String, String[]> requestParams = request.getParameterMap();

            for (String name : requestParams.keySet()) {
                String[] values = requestParams.get(name);
                String valueStr = "";
                for (int i = 0; i < values.length; i++) {
                    valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
                }
                params.put(name, valueStr);
            }

            System.out.println("收到支付宝回调，参数：" + params);

            if (alipayService.verifySignature(params)) {
                String tradeStatus = params.get("trade_status");

                if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
                    String outTradeNo = params.get("out_trade_no");
                    String tradeNo = params.get("trade_no");
                    String totalAmount = params.get("total_amount");

                    System.out.println("支付宝支付成功，订单号：" + outTradeNo + "，支付宝交易号：" + tradeNo);

                    Bill bill = billService.getBillByBillNo(outTradeNo);
                    if (bill != null) {
                        bill.setStatus("paid");
                        bill.setPayMethod("alipay");
                        bill.setPayTransactionId(tradeNo);
                        bill.setPaidAmount(Double.parseDouble(totalAmount));
                        bill.setPayTime(java.time.LocalDateTime.now());
                        billService.updateBill(bill);
                        System.out.println("账单状态已更新为已支付");
                    }
                }

                return "success";
            } else {
                System.out.println("支付宝签名验证失败");
            }
        } catch (Exception e) {
            System.out.println("处理支付宝回调异常：" + e.getMessage());
            e.printStackTrace();
        }

        return "fail";
    }

    @GetMapping("/payment/alipay/query/{billNo}")
    @ResponseBody
    public Map<String, Object> queryPayment(@PathVariable String billNo) {
        Map<String, Object> result = new HashMap<>();

        try {
            AlipayTradeQueryResponse response = alipayService.queryPayment(billNo);

            if (response != null && response.isSuccess()) {
                String tradeStatus = response.getTradeStatus();
                result.put("success", true);
                result.put("tradeStatus", tradeStatus);
                result.put("message", "查询成功");
            } else {
                result.put("success", false);
                result.put("message", "查询失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }

        return result;
    }

    @PostMapping("/payment/alipay/mock-callback")
    public String mockPaymentCallback(@RequestParam String outTradeNo,
                                     @RequestParam String tradeNo,
                                     @RequestParam String totalAmount,
                                     HttpSession session) {
        try {
            System.out.println("=== 模拟支付回调 ===");
            System.out.println("订单号：" + outTradeNo);
            System.out.println("交易号：" + tradeNo);
            System.out.println("金额：" + totalAmount);

            Bill bill = billService.getBillByBillNo(outTradeNo);
            if (bill != null) {
                bill.setStatus("paid");
                bill.setPayMethod("mock_alipay");
                bill.setPayTransactionId(tradeNo);
                bill.setPaidAmount(Double.parseDouble(totalAmount));
                bill.setPayTime(java.time.LocalDateTime.now());
                billService.updateBill(bill);
                System.out.println("账单状态已更新为已支付（模拟）");
            }

        } catch (Exception e) {
            System.out.println("处理模拟支付回调异常：" + e.getMessage());
            e.printStackTrace();
        }

        return "redirect:/user/payment-history";
    }

    @GetMapping("/user/payment-success")
    public String paymentSuccess(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/user/payment-history";
        }
        return "user-payment-success";
    }
}