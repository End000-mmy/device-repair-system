package com.example.device_repair.service;

import com.example.device_repair.entity.AiQueryParam;
import com.example.device_repair.entity.Device;
import com.example.device_repair.mapper.DeviceMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiService {

    private final DeviceMapper deviceMapper;
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper(); // 用于解析 JSON

    // 从配置文件读取 API Key 和 URL
    @Value("${deepseek.api.key}")
    private String apiKey;

    @Value("${deepseek.api.url}")
    private String apiUrl;

    public AiService(DeviceMapper deviceMapper) {
        this.deviceMapper = deviceMapper;
    }

    public List<Device> smartQuery(String question) {
        // 1. 调用真实的大模型，让 AI 提取参数
        AiQueryParam param = parseByDeepSeek(question);

        // 2. 拿着 AI 提取的参数，去查数据库
        return deviceMapper.selectByConditions(param.getKeyword(), param.getStatus());
    }

    private AiQueryParam parseByDeepSeek(String question) {
        try {
            // 构建请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            // 构建 Prompt
            String systemPrompt = "你是一个设备管理系统的智能助手。请将用户的自然语言转换为JSON格式的查询条件。\n" +
                    "设备状态枚举：0停用，1正常，2报修中。如果没有提及状态，设为null。\n" +
                    "提取设备名称作为keyword。如果没有提及名称，设为null。\n" +
                    "必须严格只返回JSON，不要返回任何其他说明文字。\n" +
                    "格式示例：{\"keyword\": \"打印机\", \"status\": 2}";

            // 构建请求体
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "deepseek-chat");
            requestBody.put("response_format", Map.of("type", "json_object")); // 强制 AI 返回 JSON

            // 构造 messages
            Map<String, String> systemMessage = Map.of("role", "system", "content", systemPrompt);
            Map<String, String> userMessage = Map.of("role", "user", "content", question);
            requestBody.put("messages", new Object[]{systemMessage, userMessage});

            // 发送 POST 请求
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, request, String.class);

            // 解析 AI 的返回结果
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                // 从大模型复杂的返回结构中提取内容
                JsonNode rootNode = objectMapper.readTree(response.getBody());
                String content = rootNode.path("choices").get(0).path("message").path("content").asText();

                System.out.println("====== AI 返回的 JSON ======");
                System.out.println(content);

                // 将 AI 返回的 JSON 字符串转成 Java 对象
                return objectMapper.readValue(content, AiQueryParam.class);
            }
        } catch (Exception e) {
            System.err.println("调用 AI 失败，使用兜底默认参数：" + e.getMessage());
        }

        // 如果 AI 挂了，返回一个空参数，防止系统崩溃
        return new AiQueryParam();
    }
}