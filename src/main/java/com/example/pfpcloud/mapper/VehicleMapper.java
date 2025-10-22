package com.example.pfpcloud.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pfpcloud.pojo.entity.Vehicle;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 车辆Mapper接口
 */
@Mapper
public interface VehicleMapper extends BaseMapper<Vehicle> {
    /**
     * 批量更新车辆位置信息
     */
    void updateBatchById(List<Vehicle> vehicles);
}
