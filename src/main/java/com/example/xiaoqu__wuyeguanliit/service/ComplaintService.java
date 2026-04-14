package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.entity.Complaint;
import com.example.xiaoqu__wuyeguanliit.mapper.ComplaintMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintService {
    @Autowired
    private ComplaintMapper complaintMapper;

    public int createComplaint(Complaint complaint) {
        complaint.setCreateTime(java.time.LocalDateTime.now());
        complaint.setStatus("待处理");
        
        String complaintNo = "CP" + System.currentTimeMillis();
        complaint.setComplaintNo(complaintNo);
        
        return complaintMapper.insert(complaint);
    }

    public Complaint getComplaintById(Integer complaintId) {
        return complaintMapper.selectById(complaintId);
    }

    public List<Complaint> getComplaintsByUserId(Integer userId) {
        return complaintMapper.selectByUserId(userId);
    }

    public List<Complaint> getAllComplaints() {
        return complaintMapper.selectAll();
    }

    public int updateComplaint(Complaint complaint) {
        return complaintMapper.update(complaint);
    }

    public List<Complaint> getComplaintsByStatus(String status) {
        return complaintMapper.selectByStatus(status);
    }

    public int countComplaintsByStatus(String status) {
        return complaintMapper.countByStatus(status);
    }

    public List<Complaint> searchComplaints(String keyword) {
        return complaintMapper.searchComplaints(keyword);
    }
    
    public int deleteComplaint(Integer complaintId) {
        return complaintMapper.deleteById(complaintId);
    }
}
