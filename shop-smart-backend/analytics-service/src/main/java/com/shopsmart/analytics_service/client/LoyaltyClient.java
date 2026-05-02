package com.shopsmart.analytics_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "LOYALTY-SERVICE")
public interface LoyaltyClient {

    @GetMapping("/loyalty/{userId}")
    Map<String, Object> getUserLoyalty(@PathVariable Long userId);
}