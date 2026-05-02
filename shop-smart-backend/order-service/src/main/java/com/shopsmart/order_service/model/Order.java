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

    private int earnedPoints;

    private LocalDateTime createdAt;
}