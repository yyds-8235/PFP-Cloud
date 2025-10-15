package com.example.pfpcloud.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.example.pfpcloud.common.Result;
import com.example.pfpcloud.pojo.vo.VehicleLocationVO;
import com.example.pfpcloud.pojo.vo.VehicleVO;
import com.example.pfpcloud.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * GIS地图控制器
 */
@RestController
@RequestMapping("/api/gis")
@RequiredArgsConstructor
@SaCheckLogin
@Tag(name = "GIS地图", description = "GIS地图相关接口")
public class GisController {

    private final VehicleService vehicleService;

    @GetMapping("/vehicles")
    @Operation(summary = "获取所有车辆位置", description = "获取所有车辆的位置信息，用于天地图显示")
    public Result<List<VehicleLocationVO>> getAllVehicleLocations() {
        try {
            List<VehicleVO> vehicles = vehicleService.getAllVehicles();
            List<VehicleLocationVO> locations = vehicles.stream()
                    .map(VehicleLocationVO::fromVehicleVO)
                    .collect(Collectors.toList());
            return Result.success(locations);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/vehicles/bounds")
    @Operation(summary = "根据地图边界获取车辆", description = "根据地图可视区域获取车辆位置")
    public Result<List<VehicleLocationVO>> getVehiclesByBounds(
            @RequestParam Double minLng,
            @RequestParam Double maxLng,
            @RequestParam Double minLat,
            @RequestParam Double maxLat) {
        try {
            List<VehicleVO> vehicles = vehicleService.getVehiclesByLocation(minLng, maxLng, minLat, maxLat);
            List<VehicleLocationVO> locations = vehicles.stream()
                    .map(VehicleLocationVO::fromVehicleVO)
                    .collect(Collectors.toList());
            return Result.success(locations);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/vehicles/anyang")
    @Operation(summary = "获取安阳市车辆", description = "获取安阳市范围内的车辆位置信息")
    public Result<List<VehicleLocationVO>> getAnyangVehicles() {
        try {
            // 安阳市的大致坐标范围
            // 经度范围：113.5 - 114.8
            // 纬度范围：35.8 - 36.5
            List<VehicleVO> vehicles = vehicleService.getVehiclesByLocation(113.5, 114.8, 35.8, 36.5);
            List<VehicleLocationVO> locations = vehicles.stream()
                    .map(VehicleLocationVO::fromVehicleVO)
                    .collect(Collectors.toList());
            return Result.success(locations);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/vehicles/fixed-points")
    @Operation(summary = "获取固定点位车辆", description = "获取安阳市几个固定点位的车辆信息")
    public Result<List<VehicleLocationVO>> getFixedPointVehicles() {
        try {
            // 这里可以定义几个固定的点位，比如安阳市的几个重要区域
            // 为了演示，我们返回所有车辆，实际应用中可以根据具体点位筛选
            List<VehicleVO> vehicles = vehicleService.getAllVehicles();
            List<VehicleLocationVO> locations = vehicles.stream()
                    .map(VehicleLocationVO::fromVehicleVO)
                    .collect(Collectors.toList());
            return Result.success(locations);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
