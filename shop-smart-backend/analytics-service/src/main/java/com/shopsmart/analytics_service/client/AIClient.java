package com.shopsmart.analytics_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@FeignClient(name = "AI-SERVICE")
public interface AIClient {

    @PostMapping("/ai/recommend")
    List<String> getRecommendations(@RequestBody Map<String, Object> request);
}