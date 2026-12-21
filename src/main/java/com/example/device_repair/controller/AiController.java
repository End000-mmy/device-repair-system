package com.example.device_repair.controller;

import com.example.device_repair.common.Result;
import com.example.device_repair.entity.Device;
import com.example.device_repair.service.AiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ai")
@Tag(name = "AI 智能查询接口")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/query")
    @Operation(summary = "自然语言查询设备", description = "传一句话，后端自动解析并查询")
    public Result<List<Device>> smartQuery(@RequestParam String question) {
        List<Device> result = aiService.smartQuery(question);
        return Result.success(result);
    }
}