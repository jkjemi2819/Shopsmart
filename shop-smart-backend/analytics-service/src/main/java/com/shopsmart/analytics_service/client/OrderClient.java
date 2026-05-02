package com.shopsmart.analytics_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@FeignClient(name = "ORDER-SERVICE")
public interface OrderClient {

    // Get all orders (we assume your order service has this)
    @GetMapping("/orders")
    List<Map<String, Object>> getAllOrders();
}