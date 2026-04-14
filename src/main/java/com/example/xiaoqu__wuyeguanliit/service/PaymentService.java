package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.entity.PaymentRecord;
import com.example.xiaoqu__wuyeguanliit.mapper.PaymentRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class PaymentService {
    @Autowired
    private PaymentRecordMapper paymentRecordMapper;

    @Autowired
    private BillService billService;

    public PaymentRecord createPayment(Integer billId, Integer userId, BigDecimal amount, String paymentMethod) {
        PaymentRecord paymentRecord = new PaymentRecord();
        paymentRecord.setBillId(billId);
        paymentRecord.setUserId(userId);
        paymentRecord.setAmount(amount);
        paymentRecord.setPaymentMethod(paymentMethod);
        paymentRecord.setStatus("pending");
        paymentRecord.setCreateTime(LocalDateTime.now());
        
        paymentRecordMapper.insert(paymentRecord);
        return paymentRecord;
    }

    public PaymentRecord getPaymentByBillId(Integer billId) {
        return paymentRecordMapper.selectByBillId(billId);
    }

    public void handlePaymentSuccess(Integer paymentId, String transactionId) {
        PaymentRecord paymentRecord = paymentRecordMapper.selectById(paymentId);
        if (paymentRecord != null) {
            paymentRecord.setStatus("success");
            paymentRecord.setTransactionId(transactionId);
            paymentRecord.setPayTime(LocalDateTime.now());
            paymentRecordMapper.update(paymentRecord);
            
            // 更新账单状态为已支付
            billService.updateBillStatus(paymentRecord.getBillId(), "paid");
        }
    }

    public void handlePaymentFailure(Integer paymentId) {
        PaymentRecord paymentRecord = paymentRecordMapper.selectById(paymentId);
        if (paymentRecord != null) {
            paymentRecord.setStatus("failed");
            paymentRecord.setPayTime(LocalDateTime.now());
            paymentRecordMapper.update(paymentRecord);
        }
    }
}