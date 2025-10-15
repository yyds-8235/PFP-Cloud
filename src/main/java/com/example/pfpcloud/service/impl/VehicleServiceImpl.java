package com.example.pfpcloud.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.pfpcloud.mapper.VehicleMapper;
import com.example.pfpcloud.pojo.dto.VehicleCreateDTO;
import com.example.pfpcloud.pojo.dto.VehicleQueryDTO;
import com.example.pfpcloud.pojo.dto.VehicleUpdateDTO;
import com.example.pfpcloud.pojo.entity.Vehicle;
import com.example.pfpcloud.pojo.vo.VehiclePageVO;
import com.example.pfpcloud.pojo.vo.VehicleVO;
import com.example.pfpcloud.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 车辆服务实现类
 */
@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleMapper vehicleMapper;

    @Override
    public VehicleVO createVehicle(VehicleCreateDTO dto) {
        // 检查车牌号是否已存在
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Vehicle::getLicensePlate, dto.getLicensePlate());
        Vehicle existingVehicle = vehicleMapper.selectOne(wrapper);
        if (existingVehicle != null) {
            throw new RuntimeException("车牌号已存在");
        }

        Vehicle vehicle = new Vehicle();
        BeanUtils.copyProperties(dto, vehicle);
        vehicleMapper.insert(vehicle);

        return VehicleVO.fromEntity(vehicle);
    }

    @Override
    public VehicleVO updateVehicle(VehicleUpdateDTO dto) {
        Vehicle existingVehicle = vehicleMapper.selectById(dto.getId());
        if (existingVehicle == null) {
            throw new RuntimeException("车辆不存在");
        }

        // 检查车牌号是否被其他车辆使用
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Vehicle::getLicensePlate, dto.getLicensePlate())
                .ne(Vehicle::getId, dto.getId());
        Vehicle duplicateVehicle = vehicleMapper.selectOne(wrapper);
        if (duplicateVehicle != null) {
            throw new RuntimeException("车牌号已被其他车辆使用");
        }

        Vehicle vehicle = new Vehicle();
        BeanUtils.copyProperties(dto, vehicle);
        vehicleMapper.updateById(vehicle);

        return VehicleVO.fromEntity(vehicleMapper.selectById(dto.getId()));
    }

    @Override
    public boolean deleteVehicle(Long id) {
        Vehicle vehicle = vehicleMapper.selectById(id);
        if (vehicle == null) {
            throw new RuntimeException("车辆不存在");
        }

        return vehicleMapper.deleteById(id) > 0;
    }

    @Override
    public VehicleVO getVehicleById(Long id) {
        Vehicle vehicle = vehicleMapper.selectById(id);
        if (vehicle == null) {
            throw new RuntimeException("车辆不存在");
        }

        return VehicleVO.fromEntity(vehicle);
    }

    @Override
    public VehiclePageVO getVehiclePage(VehicleQueryDTO queryDTO) {
        Page<Vehicle> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());

        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();

        // 车牌号模糊查询
        if (StringUtils.hasText(queryDTO.getLicensePlate())) {
            wrapper.like(Vehicle::getLicensePlate, queryDTO.getLicensePlate());
        }

        // 车型精确查询
        if (StringUtils.hasText(queryDTO.getVehicleType())) {
            wrapper.eq(Vehicle::getVehicleType, queryDTO.getVehicleType());
        }

        // 车主姓名模糊查询
        if (StringUtils.hasText(queryDTO.getOwnerName())) {
            wrapper.like(Vehicle::getOwnerName, queryDTO.getOwnerName());
        }

        // 车主电话模糊查询
        if (StringUtils.hasText(queryDTO.getOwnerPhone())) {
            wrapper.like(Vehicle::getOwnerPhone, queryDTO.getOwnerPhone());
        }

        // 车辆状态精确查询
        if (StringUtils.hasText(queryDTO.getStatus())) {
            wrapper.eq(Vehicle::getStatus, queryDTO.getStatus());
        }

        // 按创建时间倒序排列
        wrapper.orderByDesc(Vehicle::getCreateTime);

        IPage<Vehicle> vehiclePage = vehicleMapper.selectPage(page, wrapper);

        VehiclePageVO pageVO = new VehiclePageVO();
        pageVO.setRecords(vehiclePage.getRecords().stream()
                .map(VehicleVO::fromEntity)
                .collect(Collectors.toList()));
        pageVO.setTotal(vehiclePage.getTotal());
        pageVO.setCurrent(vehiclePage.getCurrent());
        pageVO.setSize(vehiclePage.getSize());
        pageVO.setPages(vehiclePage.getPages());

        return pageVO;
    }

    @Override
    public List<VehicleVO> getAllVehicles() {
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Vehicle::getCreateTime);

        List<Vehicle> vehicles = vehicleMapper.selectList(wrapper);
        return vehicles.stream()
                .map(VehicleVO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<VehicleVO> getVehiclesByLocation(Double minLng, Double maxLng, Double minLat, Double maxLat) {
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        wrapper.between(Vehicle::getLongitude, minLng, maxLng)
                .between(Vehicle::getLatitude, minLat, maxLat);

        List<Vehicle> vehicles = vehicleMapper.selectList(wrapper);
        return vehicles.stream()
                .map(VehicleVO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public boolean updateVehicleLocation(Long vehicleId, Double longitude, Double latitude) {
        LambdaUpdateWrapper<Vehicle> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Vehicle::getId, vehicleId)
                .set(Vehicle::getLongitude, longitude)
                .set(Vehicle::getLatitude, latitude);

        return vehicleMapper.update(null, wrapper) > 0;
    }

    @Override
    public boolean updateVehicleStatus(Long vehicleId, String status) {
        LambdaUpdateWrapper<Vehicle> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Vehicle::getId, vehicleId)
                .set(Vehicle::getStatus, status);

        return vehicleMapper.update(null, wrapper) > 0;
    }
}
