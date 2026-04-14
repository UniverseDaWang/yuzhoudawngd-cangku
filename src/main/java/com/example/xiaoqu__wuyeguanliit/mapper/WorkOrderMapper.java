package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.WorkOrder;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WorkOrderMapper {
    int insert(WorkOrder workOrder);
    int update(WorkOrder workOrder);
    int deleteById(Integer orderId);
    WorkOrder selectById(Integer orderId);
    List<WorkOrder> selectByUserId(Integer userId);
    List<WorkOrder> selectAll();
    List<WorkOrder> selectByStatus(String status);
    int countByStatus(String status);
    int countByUserIdAndStatus(Integer userId, String status);
}
