package com.shopsmart.analytics_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;

@FeignClient(name = "ORDER-SERVICE")
public interface OrderClient {

    // ✅ already used by your analytics
    @GetMapping("/orders")
    List<Map<String, Object>> getAllOrders();

    // ✅ ADD THIS METHOD (this fixes your error)
    @GetMapping("/orders/user/{userId}")
    List<Map<String, Object>> getOrdersByUser(@PathVariable Long userId);
}