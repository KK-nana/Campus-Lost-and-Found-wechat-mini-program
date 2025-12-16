package com.lostfound.backend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lostfound.backend.config.AppProperties;
import com.lostfound.backend.util.TagUtil;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.*;

@Service
public class BailianVisionService {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private final AppProperties appProperties;
    private final HttpClient httpClient;

    public BailianVisionService(AppProperties appProperties) {
        this.appProperties = appProperties;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofMillis(appProperties.getBailian().getTimeoutMs()))
                .build();
    }

    public List<String> recognizeChineseTags(Path imagePath) {
        if (imagePath == null) return List.of();
        String apiKey = appProperties.getBailian().getApiKey();
        if (apiKey == null || apiKey.isBlank()) return List.of();

        try {
            byte[] bytes = Files.readAllBytes(imagePath);
            String dataUri = toDataUri(imagePath, bytes);

            Map<String, Object> body = buildRequestBody(dataUri);
            String requestJson = MAPPER.writeValueAsString(body);

            String baseUrl = appProperties.getBailian().getBaseUrl().replaceAll("/+$", "");
            URI uri = URI.create(baseUrl + "/api/v1/services/aigc/multimodal-generation/generation");

            HttpRequest req = HttpRequest.newBuilder(uri)
                    .timeout(Duration.ofMillis(appProperties.getBailian().getTimeoutMs()))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestJson))
                    .build();

            HttpResponse<String> resp = httpClient.send(req, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() / 100 != 2) return List.of();

            String text = extractText(resp.body());
            return TagUtil.normalizeChineseTags(text);
        } catch (Exception e) {
            return List.of();
        }
    }

    private Map<String, Object> buildRequestBody(String dataUri) {
        String prompt = """
                你是校园失物招领助手。请根据图片内容生成“中文标签列表”。
                要求：
                1) 只输出 JSON 数组，例如：["校园卡","钥匙","黑色钱包"]
                2) 标签为中文短词，3~8 个，去重，不要解释。
                """.trim();

        Map<String, Object> textPart = Map.of("text", prompt);
        Map<String, Object> imagePart = Map.of("image", dataUri);
        Map<String, Object> message = Map.of(
                "role", "user",
                "content", List.of(textPart, imagePart)
        );
        Map<String, Object> input = Map.of("messages", List.of(message));
        Map<String, Object> params = Map.of("result_format", "message");
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("model", appProperties.getBailian().getVlModel());
        body.put("input", input);
        body.put("parameters", params);
        return body;
    }

    private static String extractText(String responseBody) {
        try {
            JsonNode root = MAPPER.readTree(responseBody);
            JsonNode node = root.at("/output/choices/0/message/content");
            if (node.isTextual()) return node.asText();
            if (node.isArray()) {
                for (JsonNode item : node) {
                    JsonNode text = item.get("text");
                    if (text != null && text.isTextual()) return text.asText();
                }
            }
            JsonNode alt = root.at("/output/text");
            if (alt != null && alt.isTextual()) return alt.asText();
            return "";
        } catch (Exception e) {
            return "";
        }
    }

    private static String toDataUri(Path imagePath, byte[] bytes) {
        String name = imagePath.getFileName().toString().toLowerCase();
        String mime = "image/jpeg";
        if (name.endsWith(".png")) mime = "image/png";
        if (name.endsWith(".webp")) mime = "image/webp";
        String base64 = Base64.getEncoder().encodeToString(bytes);
        return "data:" + mime + ";base64," + base64;
    }
}
