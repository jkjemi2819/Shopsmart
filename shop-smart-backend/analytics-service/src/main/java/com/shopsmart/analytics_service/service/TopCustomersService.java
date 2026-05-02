package com.shopsmart.analytics_service.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TopCustomersService {

    // Dummy data (customerId -> totalPoints)
    private static final Map<Long, Integer> customerPoints = new HashMap<>();

    static {
        customerPoints.put(1L, 1200);
        customerPoints.put(2L, 850);
        customerPoints.put(3L, 600);
        customerPoints.put(4L, 1500);
        customerPoints.put(5L, 400);
    }

    public List<Map.Entry<Long, Integer>> getTopCustomers() {

        List<Map.Entry<Long, Integer>> list = new ArrayList<>(customerPoints.entrySet());

        // Sort descending by points
        list.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Return top 10 (or less if not enough)
        return list.subList(0, Math.min(10, list.size()));
    }
}