package com.example.device_repair.service;

import com.example.device_repair.entity.Device;
import com.example.device_repair.mapper.DeviceMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class DeviceService {

    private final DeviceMapper deviceMapper;

    // 这里换成了 RedisTemplate<String, Object>
    private final RedisTemplate<String, Object> redisTemplate;

    public DeviceService(DeviceMapper deviceMapper, RedisTemplate<String, Object> redisTemplate) {
        this.deviceMapper = deviceMapper;
        this.redisTemplate = redisTemplate;
    }

    public List<Device> listAll() {
        String cacheKey = "device:list";

        // 1. 先查 Redis。注意：因为配了 JSON 序列化，这里拿到直接就是 List 对象，不用强转
        List<Device> cacheList = (List<Device>) redisTemplate.opsForValue().get(cacheKey);

        if (cacheList != null) {
            System.out.println("====== 走 Redis 缓存 ======");
            return cacheList;
        }

        // 2. 如果没查到，查数据库
        System.out.println("====== 查 MySQL 数据库 ======");
        List<Device> devices = deviceMapper.selectAll();

        // 3. 查完之后，直接丢进 Redis（它会自动转 JSON），设置 30 分钟过期
        if (devices != null && !devices.isEmpty()) {
            redisTemplate.opsForValue().set(cacheKey, devices, 30, TimeUnit.MINUTES);
        }

        return devices;
    }
    public PageInfo<Device> getDeviceByPage(Integer pageNum, Integer pageSize) {
        // 开启分页，PageHelper 会自动拦截接下来的 SQL，并根据方言拼接分页语句
        PageHelper.startPage(pageNum, pageSize);
        List<Device> list = deviceMapper.selectAll();
        return new PageInfo<>(list);
    }

    public void addDevice(Device device) {
        deviceMapper.insertDevice(device);
        clearCache();
    }

    public void updateDevice(Device device) {
        deviceMapper.updateDevice(device);
        clearCache();
    }

    public void deleteDevice(Long id) {
        deviceMapper.deleteDevice(id);
        clearCache();
    }

    public Device getDeviceById(Long id) {
        return deviceMapper.selectById(id);
    }

    private void clearCache() {
        redisTemplate.delete("device:list");
        System.out.println("====== Redis 缓存已清空 ======");
    }
}