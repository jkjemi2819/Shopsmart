package com.shopsmart.analytics_service.controller;

import com.shopsmart.analytics_service.service.TopCustomersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/analytics/top-customers")
public class TopCustomersController {

    @Autowired
    private TopCustomersService service;

    @GetMapping
    public List<Map.Entry<Long, Integer>> getTopCustomers() {
        return service.getTopCustomers();
    }
}