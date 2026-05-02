package com.shopsmart.analytics_service.service;

import com.shopsmart.analytics_service.client.OrderClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AnalyticsService {

    @Autowired
    private OrderClient orderClient;

    // ✅ TOTAL REVENUE
    public double getTotalRevenue() {

        List<Map<String, Object>> orders = orderClient.getAllOrders();

        double total = 0;

        for (Map<String, Object> order : orders) {
            total += Double.parseDouble(order.get("totalAmount").toString());
        }

        return total;
    }

    // ✅ TOP CUSTOMERS (based on total purchase amount)
    public List<Long> getTopCustomers() {

        List<Map<String, Object>> orders = orderClient.getAllOrders();

        Map<Long, Double> spendingMap = new HashMap<>();

        for (Map<String, Object> order : orders) {

            Long userId = Long.valueOf(order.get("userId").toString());
            double amount = Double.parseDouble(order.get("totalAmount").toString());

            spendingMap.put(userId,
                    spendingMap.getOrDefault(userId, 0.0) + amount);
        }

        // Sort by total spending (descending)
        List<Map.Entry<Long, Double>> list = new ArrayList<>(spendingMap.entrySet());

        list.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        // Return top 10 users
        List<Long> result = new ArrayList<>();

        for (int i = 0; i < Math.min(10, list.size()); i++) {
            result.add(list.get(i).getKey());
        }

        return result;
    }

    // ✅ FASTEST-SELLING ITEMS (Top Products)
    public List<Long> getTopProducts() {

        List<Map<String, Object>> orders = orderClient.getAllOrders();

        Map<Long, Integer> productCountMap = new HashMap<>();

        for (Map<String, Object> order : orders) {

            // Assuming each order has productId
            Long productId = Long.valueOf(order.get("productId").toString());

            productCountMap.put(productId,
                    productCountMap.getOrDefault(productId, 0) + 1);
        }

        // Sort by count (descending)
        List<Map.Entry<Long, Integer>> list = new ArrayList<>(productCountMap.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        // Return top 10 products
        List<Long> result = new ArrayList<>();

        for (int i = 0; i < Math.min(10, list.size()); i++) {
            result.add(list.get(i).getKey());
        }

        return result;
    }
}