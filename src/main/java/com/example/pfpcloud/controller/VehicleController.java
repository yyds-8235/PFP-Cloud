package com.example.pfpcloud.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.example.pfpcloud.common.Result;
import com.example.pfpcloud.pojo.dto.VehicleCreateDTO;
import com.example.pfpcloud.pojo.dto.VehicleQueryDTO;
import com.example.pfpcloud.pojo.dto.VehicleUpdateDTO;
import com.example.pfpcloud.pojo.vo.VehiclePageVO;
import com.example.pfpcloud.pojo.vo.VehicleVO;
import com.example.pfpcloud.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 车辆管理控制器
 */
@RestController
@RequestMapping("/api/vehicle")
@RequiredArgsConstructor
@SaCheckLogin
@Tag(name = "车辆管理", description = "车辆信息增删改查接口")
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping("/create")
    @Operation(summary = "创建车辆", description = "添加新的车辆信息")
    public Result<VehicleVO> createVehicle(@Valid @RequestBody VehicleCreateDTO dto) {
        try {
            VehicleVO vehicle = vehicleService.createVehicle(dto);
            return Result.success(vehicle);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/update")
    @Operation(summary = "更新车辆信息", description = "修改车辆信息")
    public Result<VehicleVO> updateVehicle(@Valid @RequestBody VehicleUpdateDTO dto) {
        try {
            VehicleVO vehicle = vehicleService.updateVehicle(dto);
            return Result.success(vehicle);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除车辆", description = "根据ID删除车辆")
    public Result<String> deleteVehicle(@PathVariable Long id) {
        try {
            boolean success = vehicleService.deleteVehicle(id);
            if (success) {
                return Result.success("删除成功");
            } else {
                return Result.error("删除失败");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询车辆详情", description = "根据ID查询车辆详细信息")
    public Result<VehicleVO> getVehicleById(@PathVariable Long id) {
        try {
            VehicleVO vehicle = vehicleService.getVehicleById(id);
            return Result.success(vehicle);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/page")
    @Operation(summary = "分页查询车辆", description = "支持多条件筛选的分页查询")
    public Result<VehiclePageVO> getVehiclePage(@RequestBody VehicleQueryDTO queryDTO) {
        try {
            VehiclePageVO pageVO = vehicleService.getVehiclePage(queryDTO);
            return Result.success(pageVO);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/all")
    @Operation(summary = "获取所有车辆", description = "获取所有车辆列表，用于GIS地图显示")
    public Result<List<VehicleVO>> getAllVehicles() {
        try {
            List<VehicleVO> vehicles = vehicleService.getAllVehicles();
            return Result.success(vehicles);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/location")
    @Operation(summary = "根据坐标范围查询车辆", description = "根据经纬度范围查询车辆")
    public Result<List<VehicleVO>> getVehiclesByLocation(
            @RequestParam Double minLng,
            @RequestParam Double maxLng,
            @RequestParam Double minLat,
            @RequestParam Double maxLat) {
        try {
            List<VehicleVO> vehicles = vehicleService.getVehiclesByLocation(minLng, maxLng, minLat, maxLat);
            return Result.success(vehicles);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/location/{id}")
    @Operation(summary = "更新车辆位置", description = "更新车辆的地理坐标")
    public Result<String> updateVehicleLocation(
            @PathVariable Long id,
            @RequestParam Double longitude,
            @RequestParam Double latitude) {
        try {
            boolean success = vehicleService.updateVehicleLocation(id, longitude, latitude);
            if (success) {
                return Result.success("位置更新成功");
            } else {
                return Result.error("位置更新失败");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/status/{id}")
    @Operation(summary = "更新车辆状态", description = "更新车辆在线/离线状态")
    public Result<String> updateVehicleStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        try {
            boolean success = vehicleService.updateVehicleStatus(id, status);
            if (success) {
                return Result.success("状态更新成功");
            } else {
                return Result.error("状态更新失败");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
