package com.shopsmart.analytics_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(name = "LOYALTY-SERVICE")
public interface LoyaltyClient {

    // 🔥 NEW: GET POINTS (USER + SHOP)
    @GetMapping("/loyalty/points")
    Map<String, Object> getPoints(
            @RequestParam Long userId,
            @RequestParam Long shopId
    );

    // 🔥 OPTIONAL: GET TIER ONLY
    @GetMapping("/loyalty/tier")
    String getTier(
            @RequestParam Long userId,
            @RequestParam Long shopId
    );
}