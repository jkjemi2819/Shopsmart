package com.shopsmart.analytics_service.controller;

import com.shopsmart.analytics_service.service.RedemptionStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/analytics/redemption-stats")
public class RedemptionStatsController {

    @Autowired
    private RedemptionStatsService service;

    @GetMapping
    public Map<String, Object> getStats() {
        return service.getRedemptionStats();
    }
}