package com.example.device_repair.controller;

import com.example.device_repair.common.Result;
import com.example.device_repair.entity.Device;
import com.example.device_repair.service.DeviceService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@RestController
@RequestMapping("/devices")
@Tag(name = "设备管理接口", description = "设备的增删改查操作")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    // 1. 查询所有（包上了 Result）
    @GetMapping
    public Result<List<Device>> list() {
        List<Device> devices = deviceService.listAll();
        return Result.success(devices);
    }

    // 2. 新增（注意返回类型变成了 Result<Void>，因为不需要返回具体数据）
    @PostMapping
    @Operation(summary = "新增设备", description = "传入设备名称、类型等信息")
    public Result<Void> add(@Validated @RequestBody Device device) {
        deviceService.addDevice(device);
        return Result.success(null);
    }

    // 3. 按 ID 查询（包上了 Result）
    @GetMapping("/{id}")
    public Result<Device> getById(@PathVariable Long id) {
        Device device = deviceService.getDeviceById(id);
        return Result.success(device);
    }

    // 4. 修改
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Device device) {
        device.setId(id); // 防止前端瞎传，强制用 URL 里的 ID
        deviceService.updateDevice(device);
        return Result.success(null);
    }

    // 5. 删除
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        deviceService.deleteDevice(id);
        return Result.success(null);
    }
    // 6. 分页查询
    @GetMapping("/page")
    @Operation(summary = "分页查询设备", description = "支持按页码和每页条数分页")
    public Result<PageInfo<Device>> getByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "3") Integer pageSize) {
        PageInfo<Device> pageInfo = deviceService.getDeviceByPage(pageNum, pageSize);
        return Result.success(pageInfo);
    }
}