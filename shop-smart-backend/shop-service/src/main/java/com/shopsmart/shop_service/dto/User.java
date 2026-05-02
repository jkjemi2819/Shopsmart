package com.shopsmart.shop_service.dto;

import lombok.Data;

@Data
public class User {

    private Long id;
    private String name;
    private String email;

    // Keep as String for flexibility (from JSON)
    private String role;
}