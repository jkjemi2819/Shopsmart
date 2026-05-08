package com.shopsmart.loyalty_service.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "loyalty_rules")
@Data
public class LoyaltyRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long shopId;

    private double amount;

    private int pointsPerAmount;

    private double pointValue; // optional (keep as is)
}