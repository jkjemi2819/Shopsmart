package com.shopsmart.shop_service.service;

import com.shopsmart.shop_service.model.LoyaltyRule;
import com.shopsmart.shop_service.repository.LoyaltyRuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoyaltyRuleService {

    @Autowired
    private LoyaltyRuleRepository repository;

    public LoyaltyRule createRule(LoyaltyRule rule) {
        return repository.save(rule);
    }

    public LoyaltyRule getRuleByShopId(Long shopId) {
        return repository.findByShopId(shopId);
    }
}