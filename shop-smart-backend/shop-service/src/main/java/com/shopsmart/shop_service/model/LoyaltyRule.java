package com.shopsmart.shop_service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "loyalty_rules")
public class LoyaltyRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long shopId;

    // Example: 1 point per ₹100
    private int pointsPerAmount;

    private double amount;

    // Example: 1 point = ₹1 discount
    private double pointValue;

    // Constructors
    public LoyaltyRule() {}

    public LoyaltyRule(Long shopId, int pointsPerAmount, double amount, double pointValue) {
        this.shopId = shopId;
        this.pointsPerAmount = pointsPerAmount;
        this.amount = amount;
        this.pointValue = pointValue;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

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