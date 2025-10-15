package com.example.pfpcloud.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pfpcloud.pojo.entity.Vehicle;
import org.apache.ibatis.annotations.Mapper;

/**
 * 车辆Mapper接口
 */
@Mapper
public interface VehicleMapper extends BaseMapper<Vehicle> {
}
