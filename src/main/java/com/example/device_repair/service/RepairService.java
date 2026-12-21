package com.example.device_repair.service;

import com.example.device_repair.entity.RepairOrder;
import com.example.device_repair.mapper.DeviceMapper;
import com.example.device_repair.mapper.RepairOrderMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RepairService {

    private final RepairOrderMapper repairOrderMapper;
    private final DeviceMapper deviceMapper;

    public RepairService(RepairOrderMapper repairOrderMapper, DeviceMapper deviceMapper) {
        this.repairOrderMapper = repairOrderMapper;
        this.deviceMapper = deviceMapper;
    }

    /**
     * 核心业务：提交报修
     * 1. 插入一条报修记录
     * 2. 把设备状态改成“报修中”(假设状态2是报修中)
     */
    @Transactional(rollbackFor = Exception.class) // 开启事务，如果发生任何异常，全部回滚
    public void submitRepair(RepairOrder order) {
        // 第一步：保存报修单
        repairOrderMapper.insertOrder(order);

        // 第二步：更新设备状态为 2 (报修中)
        deviceMapper.updateStatus(order.getDeviceId(), 2);

        // int a = 1 / 0;
    }
}