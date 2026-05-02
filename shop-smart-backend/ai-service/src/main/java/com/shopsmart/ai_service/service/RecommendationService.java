package com.shopsmart.ai_service.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RecommendationService {

    // Simple in-memory association (purchase pattern simulation)
    private static final Map<String, List<String>> ASSOCIATIONS = new HashMap<>();

    static {
        ASSOCIATIONS.put("bread", Arrays.asList("butter", "jam"));
        ASSOCIATIONS.put("rice", Arrays.asList("dal", "oil"));
        ASSOCIATIONS.put("milk", Arrays.asList("bread", "eggs"));
        ASSOCIATIONS.put("shampoo", Arrays.asList("conditioner"));
    }

    public List<String> recommend(List<String> purchasedItems) {

        Set<String> recommendations = new HashSet<>();

        for (String item : purchasedItems) {
            List<String> related = ASSOCIATIONS.get(item.toLowerCase());
            if (related != null) {
                recommendations.addAll(related);
            }
        }

        // remove already purchased items
        recommendations.removeAll(
                purchasedItems.stream()
                        .map(String::toLowerCase)
                        .toList()
        );

        return new ArrayList<>(recommendations);
    }
}