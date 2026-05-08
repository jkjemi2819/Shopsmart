package com.shopsmart.ai_service.service;

import org.springframework.stereotype.Service;

@Service
public class TierService {

    public enum Tier {
        GOLD, SILVER, BRONZE
    }

    public Tier getTier(int totalPoints) {

        if (totalPoints >= 1000) {
            return Tier.GOLD;
        } else if (totalPoints >= 500) {
            return Tier.SILVER;
        } else {
            return Tier.BRONZE;
        }
    }
}