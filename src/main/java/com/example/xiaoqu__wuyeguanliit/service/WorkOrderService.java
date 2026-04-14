package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.entity.WorkOrder;
import com.example.xiaoqu__wuyeguanliit.mapper.WorkOrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class WorkOrderService {
    @Autowired
    private WorkOrderMapper workOrderMapper;

    public int createWorkOrder(WorkOrder workOrder) {
        workOrder.setSubmitTime(LocalDateTime.now());
        workOrder.setStatus("待处理");
        
        String orderNo = "WO" + System.currentTimeMillis();
        workOrder.setOrderNo(orderNo);
        
        return workOrderMapper.insert(workOrder);
    }

    public WorkOrder getWorkOrderById(Integer orderId) {
        return workOrderMapper.selectById(orderId);
    }

    public List<WorkOrder> getWorkOrdersByUserId(Integer userId) {
        return workOrderMapper.selectByUserId(userId);
    }

    public List<WorkOrder> getAllWorkOrders() {
        return workOrderMapper.selectAll();
    }

    public List<WorkOrder> getWorkOrdersByStatus(String status) {
        return workOrderMapper.selectByStatus(status);
    }

    public int countByStatus(String status) {
        return workOrderMapper.countByStatus(status);
    }

    public int updateWorkOrder(WorkOrder workOrder) {
        return workOrderMapper.update(workOrder);
    }

    public int deleteWorkOrder(Integer orderId) {
        return workOrderMapper.deleteById(orderId);
    }

    public int countByUserIdAndStatus(Integer userId, String status) {
        return workOrderMapper.countByUserIdAndStatus(userId, status);
    }
}
