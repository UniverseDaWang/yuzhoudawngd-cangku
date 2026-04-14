package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.PaymentRecord;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PaymentRecordMapper {
    int insert(PaymentRecord paymentRecord);
    PaymentRecord selectById(Integer paymentId);
    PaymentRecord selectByBillId(Integer billId);
    int update(PaymentRecord paymentRecord);
}