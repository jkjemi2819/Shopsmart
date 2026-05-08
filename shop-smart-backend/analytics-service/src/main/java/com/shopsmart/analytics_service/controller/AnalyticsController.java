package com.shopsmart.analytics_service.controller;

import com.shopsmart.analytics_service.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService service;

    // ✅ TOTAL REVENUE
    @GetMapping("/revenue")
    public ResponseEntity<Double> getRevenue(){
        return ResponseEntity.ok(service.getTotalRevenue());
    }

    // ✅ TOP CUSTOMERS
    @GetMapping("/top-customers")
    public ResponseEntity<List<Long>> getTopCustomers(){
        return ResponseEntity.ok(service.getTopCustomers());
    }

    // ✅ TOP PRODUCTS
    @GetMapping("/top-products")
    public ResponseEntity<List<Long>> getTopProducts(){
        return ResponseEntity.ok(service.getTopProducts());
    }

    // 🔥 NEW: CUSTOMER DASHBOARD (STEP 5)
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard(
            @RequestParam Long userId,
            @RequestParam Long shopId
    ){
        return ResponseEntity.ok(service.getDashboard(userId, shopId));
    }
}