package com.example.device_repair.controller;

import com.example.device_repair.common.Result;
import com.example.device_repair.entity.RepairOrder;
import com.example.device_repair.service.RepairService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/repairs")
@Tag(name = "报修管理接口")
public class RepairController {

    private final RepairService repairService;

    public RepairController(RepairService repairService) {
        this.repairService = repairService;
    }

    @PostMapping
    @Operation(summary = "提交报修", description = "提交报修单，并自动锁定设备状态为报修中")
    public Result<Void> submit(@RequestBody RepairOrder order) {
        repairService.submitRepair(order);
        return Result.success(null);
    }
}