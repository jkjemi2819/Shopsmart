package com.shopsmart.ai_service.service;

import com.shopsmart.ai_service.client.OrderClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AIService {

    @Autowired
    private OrderClient orderClient;

    public List<String> getRecommendations(List<String> items){

        List<String> suggestions = new ArrayList<>();

        if(items == null || items.isEmpty()){
            return suggestions;
        }

        // 🔥 Existing Rule-based AI logic (keep this)
        if(items.contains("Rice")){
            suggestions.add("Buy Dal with 10% discount");
        }

        if(items.contains("Shampoo")){
            suggestions.add("Buy Conditioner combo offer");
        }

        if(items.contains("Bread")){
            suggestions.add("Buy Butter with discount");
        }

        // ✅ NEW: Pattern-based recommendation from orders
        List<Map<String, Object>> orders = orderClient.getAllOrders();

        Map<String, Integer> comboCount = new HashMap<>();

        for (Map<String, Object> order : orders) {

            // Assuming order contains "productName"
            String product = order.get("productName").toString();

            for (String item : items) {

                if (!product.equals(item)) {

                    String key = item + "->" + product;

                    comboCount.put(key,
                            comboCount.getOrDefault(key, 0) + 1);
                }
            }
        }

        // Find most frequent combo
        String bestCombo = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : comboCount.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                bestCombo = entry.getKey();
            }
        }

        if (bestCombo != null) {
            String[] parts = bestCombo.split("->");
            suggestions.add("Customers who bought " + parts[0] +
                    " also bought " + parts[1]);
        }

        return suggestions;
    }
}