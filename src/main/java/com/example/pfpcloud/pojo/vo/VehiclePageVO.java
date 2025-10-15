package com.example.pfpcloud.pojo.vo;

import lombok.Data;

import java.util.List;

/**
 * 车辆分页VO
 */
@Data
public class VehiclePageVO {

    /**
     * 车辆列表
     */
    private List<VehicleVO> records;

    /**
     * 总记录数
     */
    private Long total;

    /**
     * 当前页码
     */
    private Long current;

    /**
     * 每页大小
     */
    private Long size;

    /**
     * 总页数
     */
    private Long pages;
}
