package com.shopsmart.loyalty_service.dto;

public class LoyaltyRuleDTO {

    private Long shopId;
    private int pointsPerAmount;
    private double amount;
    private double pointValue;

    public LoyaltyRuleDTO() {}

    public Long getShopId() {
        return shopId;
    }

    public void setShopId(Long shopId) {
        this.shopId = shopId;
    }

    public int getPointsPerAmount() {
        return pointsPerAmount;
    }

    public void setPointsPerAmount(int pointsPerAmount) {
        this.pointsPerAmount = pointsPerAmount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getPointValue() {
        return pointValue;
    }

    public void setPointValue(double pointValue) {
        this.pointValue = pointValue;
    }
}