package com.cl.task;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.entity.YonghuEntity;
import com.cl.service.YonghuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class AccountCleanupTask {

    @Autowired
    private YonghuService yonghuService;

    @Scheduled(cron = "0 0 2 * * ?")
    public void cleanupDeletedAccounts() {
        Date sevenDaysAgo = new Date(System.currentTimeMillis() - 7 * 24 * 60 * 60 * 1000);
        
        EntityWrapper<YonghuEntity> wrapper = new EntityWrapper<>();
        wrapper.eq("is_deleted", 1);
        wrapper.lt("delete_time", sevenDaysAgo);
        
        List<YonghuEntity> deletedUsers = yonghuService.selectList(wrapper);
        
        if (deletedUsers != null && !deletedUsers.isEmpty()) {
            for (YonghuEntity user : deletedUsers) {
                yonghuService.deleteById(user.getId());
            }
        }
    }
}
