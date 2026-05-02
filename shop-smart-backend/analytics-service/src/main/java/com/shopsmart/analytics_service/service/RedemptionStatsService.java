package com.shopsmart.analytics_service.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class RedemptionStatsService {

    // Dummy data (customerId -> totalRedeemedPoints)
    private static final Map<Long, Integer> redemptionData = new HashMap<>();

    static {
        redemptionData.put(1L, 300);
        redemptionData.put(2L, 150);
        redemptionData.put(3L, 500);
        redemptionData.put(4L, 200);
    }

    public Map<String, Object> getRedemptionStats() {

        int totalRedemptions = 0;
        int totalPointsRedeemed = 0;

        for (Integer points : redemptionData.values()) {
            totalPointsRedeemed += points;
            totalRedemptions++;
        }

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalCustomersRedeemed", totalRedemptions);
        stats.put("totalPointsRedeemed", totalPointsRedeemed);

        return stats;
    }
}