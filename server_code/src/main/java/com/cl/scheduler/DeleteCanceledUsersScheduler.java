package com.cl.scheduler;

import com.cl.entity.YonghuEntity;
import com.cl.service.YonghuService;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class DeleteCanceledUsersScheduler {

    @Autowired
    private YonghuService yonghuService;

    @Scheduled(cron = "0 0 0 * * ?")
    public void deleteCanceledUsers() {
        Date sevenDaysAgo = new Date(System.currentTimeMillis() - 7 * 24 * 60 * 60 * 1000);
        
        List<YonghuEntity> canceledUsers = yonghuService.selectList(
            new EntityWrapper<YonghuEntity>()
                .eq("is_delete", 1)
                .lt("cancel_time", sevenDaysAgo)
        );
        
        if (canceledUsers != null && !canceledUsers.isEmpty()) {
            for (YonghuEntity user : canceledUsers) {
                yonghuService.deleteById(user.getId());
            }
            System.out.println("已删除" + canceledUsers.size() + "个超过7天的注销账号");
        }
    }
}
