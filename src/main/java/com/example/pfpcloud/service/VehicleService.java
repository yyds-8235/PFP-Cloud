package com.example.pfpcloud.service;

import com.example.pfpcloud.pojo.dto.VehicleCreateDTO;
import com.example.pfpcloud.pojo.dto.VehicleQueryDTO;
import com.example.pfpcloud.pojo.dto.VehicleUpdateDTO;
import com.example.pfpcloud.pojo.vo.VehiclePageVO;
import com.example.pfpcloud.pojo.vo.VehicleVO;

import java.util.List;

/**
 * 车辆服务接口
 */
public interface VehicleService {

    /**
     * 创建车辆
     */
    VehicleVO createVehicle(VehicleCreateDTO dto);

    /**
     * 更新车辆信息
     */
    VehicleVO updateVehicle(VehicleUpdateDTO dto);

    /**
     * 根据ID删除车辆
     */
    boolean deleteVehicle(Long id);

    /**
     * 根据ID查询车辆
     */
    VehicleVO getVehicleById(Long id);

    /**
     * 分页查询车辆列表
     */
    VehiclePageVO getVehiclePage(VehicleQueryDTO queryDTO);

    /**
     * 获取所有车辆列表（用于GIS地图显示）
     */
    List<VehicleVO> getAllVehicles();

    /**
     * 根据坐标范围查询车辆
     */
    List<VehicleVO> getVehiclesByLocation(Double minLng, Double maxLng, Double minLat, Double maxLat);

    /**
     * 更新车辆位置
     */
    boolean updateVehicleLocation(Long vehicleId, Double longitude, Double latitude);

    /**
     * 更新车辆状态
     */
    boolean updateVehicleStatus(Long vehicleId, String status);
}
