package com.shopsmart.ai_service.controller;

import com.shopsmart.ai_service.service.TierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tiers")
public class TierController {

    @Autowired
    private TierService service;

    // DTO class
    static class TierResponse {
        private int points;
        private String tier;

        public TierResponse(int points, String tier) {
            this.points = points;
            this.tier = tier;
        }

        public int getPoints() {
            return points;
        }

        public String getTier() {
            return tier;
        }
    }

    @GetMapping("/{points}")
    public TierResponse getTier(@PathVariable int points) {

        // ✅ FIX: get enum from service
        TierService.Tier tierEnum = service.getTier(points);

        // ✅ Convert enum → String
        return new TierResponse(points, tierEnum.name());
    }
}