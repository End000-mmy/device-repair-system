package com.example.device_repair.mapper;

import com.example.device_repair.entity.Device;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DeviceMapper {
    List<Device> selectAll();
    // 新增一台设备
    int insertDevice(Device device);
    // 根据 ID 查询设备
    Device selectById(Long id);
    // 修改设备信息
    int updateDevice(Device device);
    // 删除设备
    int deleteDevice(Long id);
    // 修改设备状态 (0停用 1正常 2报修中)
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    // AI 智能查询，根据动态条件搜设备
    List<Device> selectByConditions(@Param("keyword") String keyword, @Param("status") Integer status);
}