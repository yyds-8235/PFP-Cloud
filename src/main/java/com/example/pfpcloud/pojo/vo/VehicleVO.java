package com.example.pfpcloud.pojo.vo;

import com.example.pfpcloud.pojo.entity.Vehicle;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 车辆VO
 */
@Data
public class VehicleVO {

    /**
     * 车辆ID
     */
    private Long id;

    /**
     * 车牌号
     */
    private String licensePlate;

    /**
     * 车型（客运、货运）
     */
    private String vehicleType;

    /**
     * 车主姓名
     */
    private String ownerName;

    /**
     * 车主电话
     */
    private String ownerPhone;

    /**
     * 经度坐标
     */
    private Double longitude;

    /**
     * 纬度坐标
     */
    private Double latitude;

    /**
     * 车辆状态（在线、离线）
     */
    private String status;

    /**
     * 车辆描述
     */
    private String description;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 从实体类转换为VO
     */
    public static VehicleVO fromEntity(Vehicle vehicle) {
        if (vehicle == null) {
            return null;
        }

        VehicleVO vo = new VehicleVO();
        vo.setId(vehicle.getId());
        vo.setLicensePlate(vehicle.getLicensePlate());
        vo.setVehicleType(vehicle.getVehicleType());
        vo.setOwnerName(vehicle.getOwnerName());
        vo.setOwnerPhone(vehicle.getOwnerPhone());
        vo.setLongitude(vehicle.getLongitude());
        vo.setLatitude(vehicle.getLatitude());
        vo.setStatus(vehicle.getStatus());
        vo.setDescription(vehicle.getDescription());
        vo.setCreateTime(vehicle.getCreateTime());
        vo.setUpdateTime(vehicle.getUpdateTime());

        return vo;
    }
}
