package com.example.pfpcloud.pojo.dto;

import lombok.Data;

/**
 * 车辆查询DTO
 */
@Data
public class VehicleQueryDTO {

    /**
     * 车牌号（模糊查询）
     */
    private String licensePlate;

    /**
     * 车型（客运、货运）
     */
    private String vehicleType;

    /**
     * 车主姓名（模糊查询）
     */
    private String ownerName;

    /**
     * 车主电话（模糊查询）
     */
    private String ownerPhone;

    /**
     * 车辆状态（在线、离线）
     */
    private String status;

    /**
     * 页码
     */
    private Integer pageNum = 1;

    /**
     * 每页大小
     */
    private Integer pageSize = 10;
}
