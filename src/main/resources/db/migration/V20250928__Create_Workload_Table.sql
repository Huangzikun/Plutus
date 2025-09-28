-- 初始数据库迁移脚本
-- 创建工作量管理系统的表结构

-- 创建工作量表
CREATE TABLE IF NOT EXISTS `workload` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `semester` VARCHAR(20) NOT NULL COMMENT '学期，如：2024-2025-1',
  `workload_name` VARCHAR(100) NOT NULL COMMENT '工作量名称',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `job_type` TINYINT NOT NULL COMMENT '岗位类型：1-教学为主型，2-科研为主型，3-教学科研并重型',
  `employment_status` TINYINT NOT NULL COMMENT '在职状态：1-在职，2-新入职半年',
  `professional_title` TINYINT NOT NULL COMMENT '职称：1-未定级，2-助教，3-讲师，4-副教授，5-教授',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1-有效，0-无效',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `is_deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`),
  INDEX `idx_semester` (`semester`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_create_time` (`create_time`),
  INDEX `idx_is_deleted` (`is_deleted`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='工作量表';

-- 插入测试数据
INSERT INTO `workload` (`semester`, `workload_name`, `job_type`, `employment_status`, `professional_title`, `user_id`) VALUES
('2024-2025-1', '2024年秋季学期工作量', 1, 1, 3, 1),
('2024-2025-1', '新入职教师工作量统计', 2, 2, 2, 2),
('2024-2025-1', '科研为主型教师工作量', 3, 1, 4, 3);