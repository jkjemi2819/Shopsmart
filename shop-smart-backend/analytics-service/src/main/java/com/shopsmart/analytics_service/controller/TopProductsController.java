package com.shopsmart.analytics_service.controller;

import com.shopsmart.analytics_service.service.TopProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/analytics/top-products")
public class TopProductsController {

    @Autowired
    private TopProductsService service;

    @GetMapping
    public List<Map.Entry<String, Integer>> getTopProducts() {
        return service.getTopProducts();
    }
}