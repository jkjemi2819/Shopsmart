package com.shopsmart.order_service.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private Long userId;
    private Long shopId;

    private Double totalAmount;

    // ✅ Stores calculated loyalty points
    private int earnedPoints;

    // 🔥 FIX: use Integer instead of int (to avoid default 0 issues)
    @Transient
    private Integer pointsUsed;

    private LocalDateTime createdAt;
}