package com.shopsmart.ai_service.controller;

import com.shopsmart.ai_service.service.TierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tiers")
public class TierController {

    @Autowired
    private TierService service;

    @GetMapping("/{points}")
    public String getTier(@PathVariable int points) {
        return service.getTier(points);
    }
}