package com.example.pfpcloud.pojo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

/**
 * 车辆更新DTO
 */
@Data
public class VehicleUpdateDTO {

    /**
     * 车辆ID
     */
    @NotNull(message = "车辆ID不能为空")
    private Long id;

    /**
     * 车牌号
     */
    @NotBlank(message = "车牌号不能为空")
    @Pattern(regexp = "^[京津沪渝冀豫云辽黑湘皖鲁新苏浙赣鄂桂甘晋蒙陕吉闽贵粤青藏川宁琼使领A-Z]{1}[A-Z]{1}[A-Z0-9]{4}[A-Z0-9挂学警港澳]{1}$", message = "车牌号格式不正确")
    private String licensePlate;

    /**
     * 车型（客运、货运）
     */
    @NotBlank(message = "车型不能为空")
    private String vehicleType;

    /**
     * 车主姓名
     */
    @NotBlank(message = "车主姓名不能为空")
    private String ownerName;

    /**
     * 车主电话
     */
    @NotBlank(message = "车主电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String ownerPhone;

    /**
     * 经度坐标
     */
    @NotNull(message = "经度不能为空")
    private Double longitude;

    /**
     * 纬度坐标
     */
    @NotNull(message = "纬度不能为空")
    private Double latitude;

    /**
     * 车辆状态（在线、离线）
     */
    private String status;

    /**
     * 车辆描述
     */
    private String description;
}
