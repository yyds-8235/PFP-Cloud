-- 车辆表建表语句
CREATE TABLE `vehicle` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `license_plate` varchar(20) NOT NULL COMMENT '车牌号',
  `vehicle_type` varchar(10) NOT NULL COMMENT '车型（客运、货运）',
  `owner_name` varchar(50) NOT NULL COMMENT '车主姓名',
  `owner_phone` varchar(20) NOT NULL COMMENT '车主电话',
  `longitude` decimal(10,6) NOT NULL COMMENT '经度坐标',
  `latitude` decimal(10,6) NOT NULL COMMENT '纬度坐标',
  `status` varchar(10) DEFAULT '离线' COMMENT '车辆状态（在线、离线）',
  `description` varchar(500) DEFAULT NULL COMMENT '车辆描述',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT '0' COMMENT '逻辑删除标识（0：未删除，1：已删除）',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_license_plate` (`license_plate`),
  KEY `idx_vehicle_type` (`vehicle_type`),
  KEY `idx_status` (`status`),
  KEY `idx_location` (`longitude`,`latitude`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='车辆信息表';
