package com.example.device_repair.common;

public class Result<T> {
    private Integer code; // 状态码，200成功，500失败
    private String message; // 提示信息
    private T data; // 具体的数据（泛型）

    // 成功时的返回
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.code = 200;
        result.message = "操作成功";
        result.data = data;
        return result;
    }

    // 失败时的返回
    public static <T> Result<T> error(String message) {
        Result<T> result = new Result<>();
        result.code = 500;
        result.message = message;
        return result;
    }

    // 省略 getter 和 setter（按 Alt+Insert 自动生成）
    public Integer getCode() { return code; }
    public void setCode(Integer code) { this.code = code; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}