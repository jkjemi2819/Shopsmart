package com.shopsmart.ai_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@FeignClient(name = "ORDER-SERVICE")
public interface OrderClient {

    // ❌ OLD (keep optional)
    @GetMapping("/orders")
    List<Map<String, Object>> getAllOrders();

    // 🔥 NEW: GET ORDERS BY USER (IMPORTANT)
    @GetMapping("/orders/user/{userId}")
    List<Map<String, Object>> getOrdersByUser(
            @PathVariable Long userId
    );
}