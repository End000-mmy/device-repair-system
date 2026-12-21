package com.example.device_repair.entity;

public class AiQueryParam {
    private String keyword; // 设备名称关键字，比如“打印机”
    private Integer status; // 设备状态，比如 2 (报修中)

    // 生成 Getter 和 Setter
    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
}