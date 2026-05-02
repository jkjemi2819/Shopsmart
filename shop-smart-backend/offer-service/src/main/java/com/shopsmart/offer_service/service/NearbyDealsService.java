package com.shopsmart.offer_service.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class NearbyDealsService {

    // Dummy data (location -> deals)
    private static final Map<String, List<String>> locationDeals = new HashMap<>();

    static {
        locationDeals.put("chennai", Arrays.asList("10% off on groceries", "Buy 1 Get 1 on snacks"));
        locationDeals.put("bangalore", Arrays.asList("20% off on electronics", "Flat ₹50 off on orders above ₹500"));
        locationDeals.put("hyderabad", Arrays.asList("15% off on rice & dal combo"));
    }

    public List<String> getNearbyDeals(String location) {

        if (location == null) {
            return Collections.emptyList();
        }

        return locationDeals.getOrDefault(location.toLowerCase(), Collections.emptyList());
    }
}