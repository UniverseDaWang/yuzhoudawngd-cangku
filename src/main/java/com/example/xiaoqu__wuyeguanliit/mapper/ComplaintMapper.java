package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.Complaint;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ComplaintMapper {
    int insert(Complaint complaint);
    int update(Complaint complaint);
    Complaint selectById(Integer complaintId);
    List<Complaint> selectByUserId(Integer userId);
    List<Complaint> selectAll();
    List<Complaint> selectByStatus(String status);
    int countByStatus(String status);
    List<Complaint> searchComplaints(String keyword);
    
    int deleteById(int complaintId);
}
