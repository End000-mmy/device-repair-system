package com.example.device_repair.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("政企设备报修与台账管理平台 - 接口文档")
                        .version("1.0")
                        .description("这是由我独立开发的 Java 后端接口文档"));
    }
}