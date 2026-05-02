package com.shopsmart.loyalty_service.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "loyalty")
@Data
public class Loyalty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long userId;

    @Column(nullable = false)
    private int points = 0;

    // ✅ NEW: Loyalty Tier
    @Column(nullable = false)
    private String tier = "Bronze";
}