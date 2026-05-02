package com.shopsmart.shop_service.controller;

import com.shopsmart.shop_service.model.LoyaltyRule;
import com.shopsmart.shop_service.service.LoyaltyRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loyalty-rule")
public class LoyaltyRuleController {

    @Autowired
    private LoyaltyRuleService service;

    // Create loyalty rule
    @PostMapping
    public LoyaltyRule createRule(@RequestBody LoyaltyRule rule) {
        return service.createRule(rule);
    }

    // Get rule by shopId
    @GetMapping("/{shopId}")
    public LoyaltyRule getRule(@PathVariable Long shopId) {
        return service.getRuleByShopId(shopId);
    }
}