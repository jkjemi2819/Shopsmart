package com.shopsmart.offer_service.controller;

import com.shopsmart.offer_service.model.Offer;
import com.shopsmart.offer_service.service.OfferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/offers")
public class OfferController {

    @Autowired
    private OfferService service;

    // ✅ CREATE OFFER
    @PostMapping
    public ResponseEntity<Offer> createOffer(@RequestBody Offer offer){
        return ResponseEntity.ok(service.createOffer(offer));
    }

    // ✅ GET ALL OFFERS
    @GetMapping
    public ResponseEntity<List<Offer>> getAllOffers(){
        return ResponseEntity.ok(service.getAllOffers());
    }

    // ✅ GET OFFERS BY SHOP
    @GetMapping("/shop/{shopId}")
    public ResponseEntity<List<Offer>> getOffersByShop(@PathVariable Long shopId){
        return ResponseEntity.ok(service.getOffersByShop(shopId));
    }

    // ✅ GET OFFER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Offer> getOfferById(@PathVariable Long id){
        return ResponseEntity.ok(service.getOfferById(id));
    }

    // 🔥 NEW: PERSONALIZED OFFER (STEP 3)
    @GetMapping("/personalized")
    public ResponseEntity<Offer> getPersonalizedOffer(@RequestParam Long userId,
                                                      @RequestParam Long shopId){
        return ResponseEntity.ok(service.getPersonalizedOffer(userId, shopId));
    }

    // ✅ DELETE OFFER
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOffer(@PathVariable Long id){
        service.deleteOffer(id);
        return ResponseEntity.ok("Offer deleted successfully");
    }
}