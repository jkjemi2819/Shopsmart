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

    // ✅ ADD POINTS USING SHOP RULE
    public Loyalty addPoints(Long userId, Long shopId, double purchaseAmount){

        int points = calculatePoints(shopId, purchaseAmount);

        Loyalty loyalty = repo.findByUserId(userId)
                .orElseGet(() -> {
                    Loyalty newLoyalty = new Loyalty();
                    newLoyalty.setUserId(userId);
                    newLoyalty.setPoints(0);
                    newLoyalty.setTier("Bronze"); // ✅ default
                    return newLoyalty;
                });

        loyalty.setPoints(loyalty.getPoints() + points);

        // ✅ UPDATE TIER
        loyalty.setTier(calculateTier(loyalty.getPoints()));

        return repo.save(loyalty);
    }

    // ✅ CALCULATE POINTS FROM SHOP RULE
    public int calculatePoints(Long shopId, double purchaseAmount){

        String url = "http://localhost:8082/loyalty-rule/" + shopId;

        LoyaltyRuleDTO rule = restTemplate.getForObject(url, LoyaltyRuleDTO.class);

        if(rule == null){
            return 0;
        }

        return (int)((purchaseAmount / rule.getAmount()) * rule.getPointsPerAmount());
    }

    // ✅ GET POINTS
    public Loyalty getPoints(Long userId){

        return repo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User loyalty not found"));
    }

    // ✅ REDEEM POINTS
    public Loyalty redeem(Long userId, int points){

        Loyalty loyalty = repo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User loyalty not found"));

        if(points <= 0){
            throw new RuntimeException("Invalid redeem amount");
        }

        if(loyalty.getPoints() < points){
            throw new RuntimeException("Not enough points");
        }

        loyalty.setPoints(loyalty.getPoints() - points);

        // ✅ UPDATE TIER AFTER REDEEM
        loyalty.setTier(calculateTier(loyalty.getPoints()));

        return repo.save(loyalty);
    }

    // ✅ TIER CALCULATION LOGIC
    private String calculateTier(int points){

        if(points > 500){
            return "Gold";
        } else if(points > 100){
            return "Silver";
        } else {
            return "Bronze";
        }
    }
}