package com.example.pfpcloud.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 车辆实体类
 */
@Data
@TableName("vehicle")
public class Vehicle implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 车牌号
     */
    @TableField("license_plate")
    private String licensePlate;

    /**
     * 车型（客运、货运）
     */
    @TableField("vehicle_type")
    private String vehicleType;

    /**
     * 车主姓名
     */
    @TableField("owner_name")
    private String ownerName;

    /**
     * 车主电话
     */
    @TableField("owner_phone")
    private String ownerPhone;

    /**
     * 经度坐标
     */
    @TableField("longitude")
    private Double longitude;

    /**
     * 纬度坐标
     */
    @TableField("latitude")
    private Double latitude;

    /**
     * 车辆状态（在线、离线）
     */
    @TableField("status")
    private String status;

    /**
     * 车辆描述
     */
    @TableField("description")
    private String description;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标识
     */
    @TableLogic
    @TableField("deleted")
    private Integer deleted;
}
