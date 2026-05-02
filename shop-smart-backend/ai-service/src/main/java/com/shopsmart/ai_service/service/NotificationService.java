package com.shopsmart.ai_service.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public String generateNudge(String customerName, int daysSinceLastPurchase) {

        if (daysSinceLastPurchase >= 21) {
            return "Hi " + customerName + ", you haven’t shopped in 3 weeks — here’s a 10% discount!";
        } else if (daysSinceLastPurchase >= 14) {
            return "Hi " + customerName + ", we miss you! Come back and earn extra loyalty points.";
        } else if (daysSinceLastPurchase >= 7) {
            return "Hi " + customerName + ", check out new offers waiting for you!";
        } else {
            return "Hi " + customerName + ", thanks for shopping with us!";
        }
    }
}