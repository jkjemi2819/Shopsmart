package com.shopsmart.loyalty_service.controller;

import com.shopsmart.loyalty_service.model.Loyalty;
import com.shopsmart.loyalty_service.service.LoyaltyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loyalty")
public class LoyaltyController {

    @Autowired
    private LoyaltyService service;

    // ✅ ADD POINTS (using shop rule)
    @PostMapping("/add")
    public ResponseEntity<Loyalty> addPoints(@RequestParam Long userId,
                                             @RequestParam Long shopId,
                                             @RequestParam double purchaseAmount){
        return ResponseEntity.ok(service.addPoints(userId, shopId, purchaseAmount));
    }

    // ✅ GET USER POINTS
    @GetMapping("/{userId}")
    public ResponseEntity<Loyalty> getPoints(@PathVariable Long userId){
        return ResponseEntity.ok(service.getPoints(userId));
    }

    // ✅ REDEEM POINTS
    @PostMapping("/redeem")
    public ResponseEntity<Loyalty> redeem(@RequestParam Long userId,
                                          @RequestParam int points){
        return ResponseEntity.ok(service.redeem(userId, points));
    }
}