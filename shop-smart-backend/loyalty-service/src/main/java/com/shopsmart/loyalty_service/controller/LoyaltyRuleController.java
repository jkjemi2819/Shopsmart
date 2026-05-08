 package com.shopsmart.loyalty_service.controller;

import com.shopsmart.loyalty_service.model.LoyaltyRule;
import com.shopsmart.loyalty_service.service.LoyaltyRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loyalty-rule")
public class LoyaltyRuleController {

    @Autowired
    private LoyaltyRuleService service;

    // ✅ CREATE RULE
    @PostMapping
    public LoyaltyRule createRule(@RequestBody LoyaltyRule rule) {
        return service.createRule(rule);
    }

    // ✅ GET RULE (used in LoyaltyService)
    @GetMapping("/{shopId}")
    public LoyaltyRule getRule(@PathVariable Long shopId) {
        return service.getRule(shopId);
    }
}