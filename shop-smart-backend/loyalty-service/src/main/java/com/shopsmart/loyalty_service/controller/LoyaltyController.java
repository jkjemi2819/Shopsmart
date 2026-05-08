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

    // ✅ ADD POINTS
    @PostMapping("/add")
    public ResponseEntity<Loyalty> addPoints(@RequestParam Long userId,
                                             @RequestParam Long shopId,
                                             @RequestParam double purchaseAmount) {
        return ResponseEntity.ok(service.addPoints(userId, shopId, purchaseAmount));
    }

    // ✅ GET FULL LOYALTY
    @GetMapping("/points")
    public ResponseEntity<Loyalty> getPoints(@RequestParam Long userId,
                                             @RequestParam Long shopId) {
        return ResponseEntity.ok(service.getPoints(userId, shopId));
    }

    // 🔥 NEW: GET ONLY TIER
    @GetMapping("/tier")
    public ResponseEntity<String> getTier(@RequestParam Long userId,
                                          @RequestParam Long shopId) {
        return ResponseEntity.ok(service.getTier(userId, shopId));
    }

    // 🔥 NEW: VALIDATE TIER
    @GetMapping("/tier/validate")
    public ResponseEntity<String> validateTier(@RequestParam Long userId,
                                               @RequestParam Long shopId) {
        return ResponseEntity.ok(service.validateTier(userId, shopId));
    }

    // 🔥 REDEEM
    @PostMapping("/redeem")
    public ResponseEntity<Loyalty> redeem(@RequestParam Long userId,
                                          @RequestParam Long shopId,
                                          @RequestParam int points) {
        return ResponseEntity.ok(service.redeem(userId, shopId, points));
    }

    // 🔥 UPDATE
    @PutMapping("/update")
    public ResponseEntity<Loyalty> updateLoyalty(@RequestParam Long userId,
                                                 @RequestParam Long shopId,
                                                 @RequestBody Loyalty loyalty) {
        return ResponseEntity.ok(service.updateLoyalty(userId, shopId, loyalty));
    }

    // 🔥 DELETE
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteLoyalty(@RequestParam Long userId,
                                                @RequestParam Long shopId) {
        service.deleteLoyalty(userId, shopId);
        return ResponseEntity.ok("Loyalty deleted successfully");
    }
}