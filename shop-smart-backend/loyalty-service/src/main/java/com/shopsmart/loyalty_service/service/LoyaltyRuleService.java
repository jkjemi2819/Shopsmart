package com.shopsmart.loyalty_service.service;

import com.shopsmart.loyalty_service.model.LoyaltyRule;
import com.shopsmart.loyalty_service.repository.LoyaltyRuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoyaltyRuleService {

    @Autowired
    private LoyaltyRuleRepository repo;

    // ✅ CREATE RULE
    public LoyaltyRule createRule(LoyaltyRule rule) {
        return repo.save(rule);
    }

    // ✅ GET RULE BY SHOP (IMPORTANT for Order Service)
    public LoyaltyRule getRule(Long shopId) {
        return repo.findByShopId(shopId)
                .orElseThrow(() -> new RuntimeException("Rule not found"));
    }
}