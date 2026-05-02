package com.shopsmart.ai_service.service;

import org.springframework.stereotype.Service;

@Service
public class TierService {

    public String getTier(int totalPoints) {

        if (totalPoints >= 1000) {
            return "GOLD";
        } else if (totalPoints >= 500) {
            return "SILVER";
        } else {
            return "BRONZE";
        }
    }
}