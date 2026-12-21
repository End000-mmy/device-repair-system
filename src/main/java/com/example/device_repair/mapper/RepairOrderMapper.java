package com.example.device_repair.mapper;

import com.example.device_repair.entity.RepairOrder;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RepairOrderMapper {
    // 新增报修单
    int insertOrder(RepairOrder order);
}