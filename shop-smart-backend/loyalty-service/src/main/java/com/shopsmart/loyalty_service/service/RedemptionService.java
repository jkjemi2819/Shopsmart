package com.shopsmart.loyalty_service.service;

import org.springframework.stereotype.Service;

@Service
public class RedemptionService {

    public String redeemPoints(Long customerId, int availablePoints, int pointsToRedeem) {

        if (pointsToRedeem <= 0) {
            return "Invalid redemption amount";
        }

        if (availablePoints < pointsToRedeem) {
            return "Insufficient loyalty points";
        }

        int remainingPoints = availablePoints - pointsToRedeem;

        return "Redemption successful. Remaining points: " + remainingPoints;
    }
}