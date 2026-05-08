package com.shopsmart.loyalty_service.service;

import com.shopsmart.loyalty_service.model.Loyalty;
import com.shopsmart.loyalty_service.repository.LoyaltyRepository;
import com.shopsmart.loyalty_service.dto.LoyaltyRuleDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LoyaltyService {

    @Autowired
    private LoyaltyRepository repo;

    @Autowired
    private RestTemplate restTemplate;

    // ✅ ADD POINTS (USER + SHOP)
    public Loyalty addPoints(Long userId, Long shopId, double purchaseAmount) {

        int points = calculatePoints(shopId, purchaseAmount);

        Loyalty loyalty = repo.findByUserIdAndShopId(userId, shopId)
                .orElseGet(() -> {
                    Loyalty newLoyalty = new Loyalty();
                    newLoyalty.setUserId(userId);
                    newLoyalty.setShopId(shopId);
                    newLoyalty.setPoints(0);
                    newLoyalty.setTier("BRONZE");
                    return newLoyalty;
                });

        loyalty.setPoints(loyalty.getPoints() + points);

        // 🔥 ALWAYS UPDATE TIER
        loyalty.setTier(calculateTier(loyalty.getPoints()));

        return repo.save(loyalty);
    }

    // ✅ CALCULATE POINTS FROM RULE
    public int calculatePoints(Long shopId, double purchaseAmount) {

        try {
            String url = "http://LOYALTY-SERVICE/loyalty-rule/" + shopId;

            LoyaltyRuleDTO rule = restTemplate.getForObject(url, LoyaltyRuleDTO.class);

            if (rule == null) return 0;

            return (int) ((purchaseAmount / rule.getAmount()) * rule.getPointsPerAmount());

        } catch (Exception e) {
            return 0;
        }
    }

    // ✅ GET FULL LOYALTY
    public Loyalty getPoints(Long userId, Long shopId) {

        return repo.findByUserIdAndShopId(userId, shopId)
                .orElseThrow(() -> new RuntimeException("Loyalty not found"));
    }

    // 🔥 NEW: GET ONLY TIER (STEP 6)
    public String getTier(Long userId, Long shopId) {

        Loyalty loyalty = repo.findByUserIdAndShopId(userId, shopId)
                .orElseThrow(() -> new RuntimeException("Loyalty not found"));

        return loyalty.getTier();
    }

    // 🔥 NEW: VALIDATE & REFRESH TIER
    public String validateTier(Long userId, Long shopId) {

        Loyalty loyalty = repo.findByUserIdAndShopId(userId, shopId)
                .orElseThrow(() -> new RuntimeException("Loyalty not found"));

        String newTier = calculateTier(loyalty.getPoints());

        // update if mismatch
        if (!loyalty.getTier().equals(newTier)) {
            loyalty.setTier(newTier);
            repo.save(loyalty);
        }

        return newTier;
    }

    // ✅ REDEEM POINTS
    public Loyalty redeem(Long userId, Long shopId, int points) {

        Loyalty loyalty = repo.findByUserIdAndShopId(userId, shopId)
                .orElseThrow(() -> new RuntimeException("Loyalty not found"));

        if (points <= 0) {
            throw new RuntimeException("Invalid redeem amount");
        }

        if (loyalty.getPoints() < points) {
            throw new RuntimeException("Not enough points");
        }

        loyalty.setPoints(loyalty.getPoints() - points);

        // 🔥 UPDATE TIER AFTER REDEEM
        loyalty.setTier(calculateTier(loyalty.getPoints()));

        return repo.save(loyalty);
    }

    // ✅ UPDATE
    public Loyalty updateLoyalty(Long userId, Long shopId, Loyalty updated) {

        Loyalty existing = repo.findByUserIdAndShopId(userId, shopId)
                .orElseThrow(() -> new RuntimeException("Not found"));

        existing.setPoints(updated.getPoints());
        existing.setTier(calculateTier(updated.getPoints())); // 🔥 FIX

        return repo.save(existing);
    }

    // ✅ DELETE
    public void deleteLoyalty(Long userId, Long shopId) {

        Loyalty loyalty = repo.findByUserIdAndShopId(userId, shopId)
                .orElseThrow(() -> new RuntimeException("Not found"));

        repo.delete(loyalty);
    }

    // ✅ TIER LOGIC
    private String calculateTier(int points) {

        if (points > 500) return "GOLD";
        else if (points > 100) return "SILVER";
        else return "BRONZE";
    }
}