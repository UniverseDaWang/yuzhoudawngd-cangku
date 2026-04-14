package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.entity.Bill;
import com.example.xiaoqu__wuyeguanliit.mapper.BillMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BillService {
    @Autowired
    private BillMapper billMapper;

    public int createBill(Bill bill) {
        bill.setCreateTime(java.time.LocalDateTime.now());
        bill.setStatus("unpaid");
        return billMapper.insert(bill);
    }

    public Bill getBillById(Integer billId) {
        return billMapper.selectById(billId);
    }
    
    public Bill getBillByBillNo(String billNo) {
        return billMapper.selectByBillNo(billNo);
    }

    public List<Bill> getBillsByUserId(Integer userId) {
        return billMapper.selectByUserId(userId);
    }

    public List<Bill> getAllBills() {
        return billMapper.selectAll();
    }

    public List<Bill> getBillsByStatus(String status) {
        return billMapper.selectByStatus(status);
    }

    public int updateBill(Bill bill) {
        return billMapper.update(bill);
    }

    public int deleteBill(Integer billId) {
        return billMapper.deleteById(billId);
    }

    public int countByUserIdAndStatus(Integer userId, String status) {
        return billMapper.countByUserIdAndStatus(userId, status);
    }

    public void updateBillStatus(Integer billId, String status) {
        Bill bill = billMapper.selectById(billId);
        if (bill != null) {
            bill.setStatus(status);
            billMapper.update(bill);
        }
    }

    public List<Bill> searchBills(String keyword) {
        return billMapper.searchBills(keyword);
    }

    public List<Bill> getOverdueBills() {
        return billMapper.selectOverdueBills();
    }

    public int updateOverdueBills() {
        return billMapper.updateOverdueStatus();
    }

    public Map<String, Object> getBillsByPage(int page, int pageSize, String keyword, String status) {
        Map<String, Object> result = new HashMap<>();
        int offset = (page - 1) * pageSize;
        
        List<Bill> bills;
        int total;
        
        if (status != null && !status.trim().isEmpty()) {
            Map<String, Object> params = new HashMap<>();
            params.put("offset", offset);
            params.put("limit", pageSize);
            params.put("status", status);
            bills = billMapper.selectByStatusPage(params);
            total = billMapper.countByStatus(status);
        } else if (keyword != null && !keyword.trim().isEmpty()) {
            Map<String, Object> params = new HashMap<>();
            params.put("offset", offset);
            params.put("limit", pageSize);
            params.put("keyword", keyword);
            bills = billMapper.searchByPage(params);
            total = billMapper.countSearchBills(keyword);
        } else {
            Map<String, Object> params = new HashMap<>();
            params.put("offset", offset);
            params.put("limit", pageSize);
            bills = billMapper.selectByPage(params);
            total = billMapper.countAllBills();
        }
        
        int totalPages = (int) Math.ceil((double) total / pageSize);
        
        result.put("bills", bills);
        result.put("currentPage", page);
        result.put("pageSize", pageSize);
        result.put("total", total);
        result.put("totalPages", totalPages);
        
        return result;
    }
}