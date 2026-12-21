package com.example.device_repair;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.device_repair.mapper")
public class DeviceRepairApplication {

	public static void main(String[] args) {
		SpringApplication.run(DeviceRepairApplication.class, args);
	}

}
