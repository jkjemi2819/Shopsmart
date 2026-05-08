package com.shopsmart.loyalty_service.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(
        name = "loyalty",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"userId", "shopId"})
        }
)
@Data
public class Loyalty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ User
    @Column(nullable = false)
    private Long userId;

    // 🔥 NEW: Shop-wise tracking
    @Column(nullable = false)
    private Long shopId;

    // ✅ Points per shop
    @Column(nullable = false)
    private int points = 0;

    // ✅ Loyalty Tier (can be per shop or overall later)
    @Column(nullable = false)
    private String tier = "Bronze";
}