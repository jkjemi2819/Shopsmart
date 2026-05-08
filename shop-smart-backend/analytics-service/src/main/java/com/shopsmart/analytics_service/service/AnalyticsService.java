package com.shopsmart.analytics_service.service;

import com.shopsmart.analytics_service.client.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AnalyticsService {

    @Autowired
    private OrderClient orderClient;

    @Autowired
    private LoyaltyClient loyaltyClient;

    @Autowired
    private OfferClient offerClient;

    @Autowired
    private AIClient aiClient;

    // ================= EXISTING METHODS =================

    // ✅ TOTAL REVENUE
    public double getTotalRevenue() {

        List<Map<String, Object>> orders = orderClient.getAllOrders();

        if (orders == null || orders.isEmpty()) return 0;

        double total = 0;

        for (Map<String, Object> order : orders) {
            if (order.get("totalAmount") != null) {
                total += Double.parseDouble(order.get("totalAmount").toString());
            }
        }

        return total;
    }

    // ✅ TOP CUSTOMERS
    public List<Long> getTopCustomers() {

        List<Map<String, Object>> orders = orderClient.getAllOrders();

        if (orders == null || orders.isEmpty()) return List.of();

        Map<Long, Double> spendingMap = new HashMap<>();

        for (Map<String, Object> order : orders) {

            if (order.get("userId") == null || order.get("totalAmount") == null)
                continue;

            Long userId = Long.valueOf(order.get("userId").toString());
            double amount = Double.parseDouble(order.get("totalAmount").toString());

            spendingMap.put(userId,
                    spendingMap.getOrDefault(userId, 0.0) + amount);
        }

        List<Map.Entry<Long, Double>> list = new ArrayList<>(spendingMap.entrySet());

        list.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        List<Long> result = new ArrayList<>();

        for (int i = 0; i < Math.min(10, list.size()); i++) {
            result.add(list.get(i).getKey());
        }

        return result;
    }

    // ✅ TOP PRODUCTS (shop-based simulation)
    public List<Long> getTopProducts() {

        List<Map<String, Object>> orders = orderClient.getAllOrders();

        if (orders == null || orders.isEmpty()) return List.of();

        Map<Long, Integer> shopCountMap = new HashMap<>();

        for (Map<String, Object> order : orders) {

            if (order.get("shopId") == null)
                continue;

            Long shopId = Long.valueOf(order.get("shopId").toString());

            shopCountMap.put(shopId,
                    shopCountMap.getOrDefault(shopId, 0) + 1);
        }

        List<Map.Entry<Long, Integer>> list = new ArrayList<>(shopCountMap.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        List<Long> result = new ArrayList<>();

        for (int i = 0; i < Math.min(10, list.size()); i++) {
            result.add(list.get(i).getKey());
        }

        return result;
    }

    // ================= 🔥 DASHBOARD (FIXED) =================

    public Map<String, Object> getDashboard(Long userId, Long shopId) {

        Map<String, Object> response = new HashMap<>();

        // 🔹 Loyalty
        try {
            Map<String, Object> loyalty =
                    loyaltyClient.getPoints(userId, shopId);

            response.put("points", loyalty.get("points"));
            response.put("tier", loyalty.get("tier"));
        } catch (Exception e) {
            response.put("points", 0);
            response.put("tier", "UNKNOWN");
        }

        // 🔹 Offer
        try {
            Map<String, Object> offer =
                    offerClient.getPersonalizedOffer(userId, shopId);

            response.put("offer", offer);
        } catch (Exception e) {
            response.put("offer", "No offer available");
        }

        // 🔹 Orders
        try {
            List<Map<String, Object>> orders =
                    orderClient.getOrdersByUser(userId);

            response.put("recentOrders",
                    orders.size() > 5 ? orders.subList(0, 5) : orders);
        } catch (Exception e) {
            response.put("recentOrders", List.of());
        }

        // 🔹 AI Suggestions
        try {
            List<String> suggestions =
                    aiClient.getRecommendations(Map.of("userId", userId));

            response.put("aiSuggestions", suggestions);
        } catch (Exception e) {
            response.put("aiSuggestions", List.of());
        }

        return response;
    }
}