package com.shopsmart.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(name = "LOYALTY-SERVICE")
public interface LoyaltyClient {

    // 🔥 GET POINTS (USER + SHOP)
    @GetMapping("/loyalty/points")
    Map<String, Object> getPoints(
            @RequestParam Long userId,
            @RequestParam Long shopId
    );

    // 🔥 ADD POINTS
    @PostMapping("/loyalty/add")
    void addPoints(
            @RequestParam Long userId,
            @RequestParam Long shopId,
            @RequestParam double purchaseAmount
    );

    // 🔥 REDEEM (UPDATED)
    @PostMapping("/loyalty/redeem")
    void redeem(
            @RequestParam Long userId,
            @RequestParam Long shopId,
            @RequestParam int points
    );
}