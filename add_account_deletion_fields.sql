-- 为yonghu表添加用户注销相关字段
-- is_deleted: 0-未注销，1-已注销
-- delete_time: 注销时间

ALTER TABLE `yonghu` ADD COLUMN `is_deleted` INT(11) NULL DEFAULT 0 COMMENT '是否注销(0:未注销,1:已注销)';
ALTER TABLE `yonghu` ADD COLUMN `delete_time` DATETIME NULL COMMENT '注销时间';
