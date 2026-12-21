package com.example.device_repair.entity;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public class Device {
    private Long id;
    @NotBlank(message = "设备名称不能为空") // 加这个
    private String name;
    private String type;
    private Integer status;
    private LocalDateTime createTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}