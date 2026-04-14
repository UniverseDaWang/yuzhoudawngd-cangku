package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.Bill;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface BillMapper {
    int insert(Bill bill);
    int update(Bill bill);
    int deleteById(Integer billId);
    Bill selectById(Integer billId);
    Bill selectByBillNo(String billNo);
    List<Bill> selectByUserId(Integer userId);
    List<Bill> selectAll();
    List<Bill> selectByStatus(String status);
    int countByUserIdAndStatus(Integer userId, String status);
    List<Bill> searchBills(String keyword);
    List<Bill> selectOverdueBills();
    int updateOverdueStatus();
    List<Bill> selectByPage(Map<String, Object> params);
    int countAllBills();
    List<Bill> searchByPage(Map<String, Object> params);
    int countSearchBills(@Param("keyword") String keyword);
    List<Bill> selectByStatusPage(Map<String, Object> params);
    int countByStatus(@Param("status") String status);
}