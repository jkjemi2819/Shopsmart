package com.shopsmart.ai_service.service;

import com.shopsmart.ai_service.client.OrderClient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.Duration;
import java.util.*;

@Service
public class AIService {

    private final OrderClient orderClient;

    // ✅ Constructor Injection (BEST PRACTICE)
    public AIService(OrderClient orderClient) {
        this.orderClient = orderClient;
    }

    // 🔥 FINAL FIXED METHOD
    public List<String> getRecommendations(Long userId, List<String> purchasedItems){

        List<String> suggestions = new ArrayList<>();

        try {
            // ✅ Get user orders
            List<Map<String, Object>> orders =
                    orderClient.getOrdersByUser(userId);

            // ✅ Case 1: No orders
            if (orders == null || orders.isEmpty()) {
                suggestions.add("Start shopping to get personalized offers!");
            } else {

                // 🔹 Frequent shop detection
                Map<Long, Integer> shopCount = new HashMap<>();

                for (Map<String, Object> order : orders) {

                    if(order.get("shopId") == null) continue;

                    Long shopId = Long.valueOf(order.get("shopId").toString());

                    shopCount.put(shopId,
                            shopCount.getOrDefault(shopId, 0) + 1);
                }

                Long bestShop = null;
                int max = 0;

                for(Map.Entry<Long, Integer> entry : shopCount.entrySet()){
                    if(entry.getValue() > max){
                        max = entry.getValue();
                        bestShop = entry.getKey();
                    }
                }

                if(bestShop != null){
                    suggestions.add("You frequently shop at Shop " + bestShop +
                            " — check exclusive offers!");
                }

                // 🔹 High spender
                double totalSpent = 0;

                for (Map<String, Object> order : orders) {
                    if(order.get("totalAmount") != null){
                        totalSpent += Double.parseDouble(order.get("totalAmount").toString());
                    }
                }

                if(totalSpent > 5000){
                    suggestions.add("You are a premium customer — unlock 20% discount!");
                }

                // 🔹 Order frequency
                if(orders.size() > 5){
                    suggestions.add("Frequent shopper bonus unlocked!");
                }
            }

            // 🔥 NEW: Use purchasedItems (IMPORTANT ADD)
            if (purchasedItems != null && !purchasedItems.isEmpty()) {
                for (String item : purchasedItems) {
                    suggestions.add("Because you bought " + item + " → try similar products!");
                }
            }

        } catch (Exception e){
            suggestions.add("Unable to generate recommendations");
        }

        return suggestions;
    }

    // ✅ ENGAGEMENT (NO CHANGE NEEDED)
    public Map<String, String> getEngagement(Long userId){

        Map<String, String> response = new HashMap<>();

        try {
            List<Map<String, Object>> orders =
                    orderClient.getOrdersByUser(userId);

            if (orders == null || orders.isEmpty()) {
                response.put("message", "Start shopping to earn rewards!");
                return response;
            }

            LocalDateTime lastOrderDate = null;

            for (Map<String, Object> order : orders) {

                if(order.get("createdAt") == null) continue;

                LocalDateTime orderDate =
                        LocalDateTime.parse(order.get("createdAt").toString());

                if(lastOrderDate == null || orderDate.isAfter(lastOrderDate)){
                    lastOrderDate = orderDate;
                }
            }

            long days = Duration
                    .between(lastOrderDate, LocalDateTime.now())
                    .toDays();

            if(days >= 3){
                response.put("message",
                        "You haven’t shopped in " + days +
                                " days — enjoy 10% discount!");
            } else {
                response.put("message",
                        "You are an active shopper — keep earning rewards!");
            }

        } catch (Exception e){
            response.put("message", "Unable to fetch engagement data");
        }

        return response;
    }
}