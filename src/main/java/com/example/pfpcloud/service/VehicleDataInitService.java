package com.example.pfpcloud.service;

import com.example.pfpcloud.pojo.dto.VehicleCreateDTO;
import com.example.pfpcloud.pojo.vo.VehicleVO;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 车辆数据初始化服务
 * 为安阳市创建一些固定的车辆点位用于演示
 */
@Service
@RequiredArgsConstructor
public class VehicleDataInitService implements CommandLineRunner {

    private final VehicleService vehicleService;

    @Override
    public void run(String... args) throws Exception {
        // 检查是否已有数据，如果有则不初始化
        List<VehicleVO> existingVehicles = vehicleService.getAllVehicles();
        if (!existingVehicles.isEmpty()) {
            return;
        }

        // 安阳市的几个固定点位坐标
        List<VehicleCreateDTO> initVehicles = createAnyangFixedPoints();

        for (VehicleCreateDTO dto : initVehicles) {
            try {
                vehicleService.createVehicle(dto);
            } catch (Exception e) {
                // 忽略重复数据错误
                System.out.println("车辆数据初始化跳过: " + dto.getLicensePlate());
            }
        }

        System.out.println("安阳市车辆数据初始化完成，共创建 " + initVehicles.size() + " 个固定点位");
    }

    /**
     * 创建安阳市固定点位车辆数据
     */
    private List<VehicleCreateDTO> createAnyangFixedPoints() {
        List<VehicleCreateDTO> vehicles = new ArrayList<>();

        // 安阳市中心区域
        vehicles.add(createVehicle("豫A12345", "客运", "张三", "13800138001", 114.35, 36.10, "在线"));
        vehicles.add(createVehicle("豫A12346", "货运", "李四", "13800138002", 114.36, 36.11, "在线"));

        // 安阳市北站区域
        vehicles.add(createVehicle("豫A12347", "客运", "王五", "13800138003", 114.30, 36.15, "离线"));
        vehicles.add(createVehicle("豫A12348", "货运", "赵六", "13800138004", 114.31, 36.16, "在线"));

        // 安阳市南站区域
        vehicles.add(createVehicle("豫A12349", "客运", "孙七", "13800138005", 114.40, 36.05, "在线"));
        vehicles.add(createVehicle("豫A12350", "货运", "周八", "13800138006", 114.41, 36.06, "离线"));

        // 安阳市东站区域
        vehicles.add(createVehicle("豫A12351", "客运", "吴九", "13800138007", 114.45, 36.12, "在线"));
        vehicles.add(createVehicle("豫A12352", "货运", "郑十", "13800138008", 114.46, 36.13, "在线"));

        // 安阳市西站区域
        vehicles.add(createVehicle("豫A12353", "客运", "冯十一", "13800138009", 114.25, 36.08, "离线"));
        vehicles.add(createVehicle("豫A12354", "货运", "陈十二", "13800138010", 114.26, 36.09, "在线"));

        return vehicles;
    }

    /**
     * 创建车辆DTO的辅助方法
     */
    private VehicleCreateDTO createVehicle(String licensePlate, String vehicleType,
            String ownerName, String ownerPhone,
            Double longitude, Double latitude, String status) {
        VehicleCreateDTO dto = new VehicleCreateDTO();
        dto.setLicensePlate(licensePlate);
        dto.setVehicleType(vehicleType);
        dto.setOwnerName(ownerName);
        dto.setOwnerPhone(ownerPhone);
        dto.setLongitude(longitude);
        dto.setLatitude(latitude);
        dto.setStatus(status);
        dto.setDescription("安阳市" + vehicleType + "车辆");
        return dto;
    }
}
