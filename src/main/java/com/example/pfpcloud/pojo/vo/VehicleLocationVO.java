package com.example.pfpcloud.pojo.vo;

import lombok.Data;

/**
 * 车辆位置VO（用于GIS地图显示）
 */
@Data
public class VehicleLocationVO {

    /**
     * 车辆ID
     */
    private Long id;

    /**
     * 车牌号
     */
    private String licensePlate;

    /**
     * 车型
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
     * 车辆状态
     */
    private String status;

    /**
     * 车辆描述
     */
    private String description;

    /**
     * 从VehicleVO转换
     */
    public static VehicleLocationVO fromVehicleVO(VehicleVO vehicleVO) {
        if (vehicleVO == null) {
            return null;
        }

        VehicleLocationVO locationVO = new VehicleLocationVO();
        locationVO.setId(vehicleVO.getId());
        locationVO.setLicensePlate(vehicleVO.getLicensePlate());
        locationVO.setVehicleType(vehicleVO.getVehicleType());
        locationVO.setOwnerName(vehicleVO.getOwnerName());
        locationVO.setOwnerPhone(vehicleVO.getOwnerPhone());
        locationVO.setLongitude(vehicleVO.getLongitude());
        locationVO.setLatitude(vehicleVO.getLatitude());
        locationVO.setStatus(vehicleVO.getStatus());
        locationVO.setDescription(vehicleVO.getDescription());

        return locationVO;
    }
}
