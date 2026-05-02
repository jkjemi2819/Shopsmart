package com.shopsmart.loyalty_service.controller;

import com.shopsmart.loyalty_service.service.RedemptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redemptions")
public class RedemptionController {

    @Autowired
    private RedemptionService service;

    @PostMapping
    public String redeem(@RequestParam Long customerId,
                         @RequestParam int availablePoints,
                         @RequestParam int pointsToRedeem) {

        return service.redeemPoints(customerId, availablePoints, pointsToRedeem);
    }
}