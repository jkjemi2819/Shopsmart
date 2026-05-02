package com.shopsmart.shop_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "shops")
@Data
public class Shop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long shopId;

    @NotBlank(message = "Shop name is required")
    private String name;

    @NotBlank(message = "Location is required")
    private String location;

    // Retailer ID from User Service
    private Long ownerId;
}