package com.shopsmart.analytics_service.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TopProductsService {

    // Dummy data (productName -> quantitySold)
    private static final Map<String, Integer> productSales = new HashMap<>();

    static {
        productSales.put("Rice", 150);
        productSales.put("Dal", 120);
        productSales.put("Bread", 200);
        productSales.put("Milk", 180);
        productSales.put("Oil", 90);
    }

    public List<Map.Entry<String, Integer>> getTopProducts() {

        List<Map.Entry<String, Integer>> list = new ArrayList<>(productSales.entrySet());

        // Sort descending by quantity sold
        list.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Return top 10 (or less)
        return list.subList(0, Math.min(10, list.size()));
    }
}