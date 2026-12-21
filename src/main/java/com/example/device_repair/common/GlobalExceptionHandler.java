package com.example.device_repair.common;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 拦截所有 Exception 异常
    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception e) {
        e.printStackTrace(); // 打印在控制台方便你自己看
        return Result.error("系统繁忙，请稍后再试！错误信息：" + e.getMessage());
    }
}