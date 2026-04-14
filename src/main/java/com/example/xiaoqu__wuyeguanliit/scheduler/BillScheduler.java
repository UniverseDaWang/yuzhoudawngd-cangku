package com.example.xiaoqu__wuyeguanliit.scheduler;

import com.example.xiaoqu__wuyeguanliit.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BillScheduler {

    @Autowired
    private BillService billService;

    @Scheduled(cron = "0 0 0 * * ?")
    public void updateOverdueBills() {
        int updatedCount = billService.updateOverdueBills();
        if (updatedCount > 0) {
            System.out.println("定时任务: 已将 " + updatedCount + " 条账单标记为逾期状态");
        }
    }
}
