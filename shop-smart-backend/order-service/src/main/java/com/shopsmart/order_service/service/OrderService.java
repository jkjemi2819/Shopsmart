package com.shopsmart.order_service.service;

import com.shopsmart.order_service.client.*;
import com.shopsmart.order_service.model.Order;
import com.shopsmart.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    @Autowired
    private UserClient userClient;

    @Autowired
    private ShopClient shopClient;

    @Autowired
    private LoyaltyClient loyaltyClient;

    @Autowired
    private OfferClient offerClient;

    // ✅ CREATE ORDER
    public Order create(Order order){

        // Validate
        userClient.getUser(order.getUserId());
        shopClient.getShop(order.getShopId());

        order.setCreatedAt(LocalDateTime.now());

        // 🔥 STEP 1: PERSONALIZED OFFER
        try {
            Map<String, Object> offer =
                    offerClient.getPersonalizedOffer(order.getUserId(), order.getShopId());

            if (offer != null && offer.get("discount") != null) {

                int discount = Integer.parseInt(offer.get("discount").toString());

                double original = order.getTotalAmount();
                double finalAmount = original - (original * discount / 100);

                order.setTotalAmount(finalAmount);
            }
        } catch (Exception e) {
            // fallback ignore
        }

        // 🔥 STEP 2: APPLY LOYALTY (USER + SHOP)
        try {
            Map<String, Object> loyalty =
                    loyaltyClient.getPoints(order.getUserId(), order.getShopId());

            if (loyalty != null && loyalty.get("points") != null) {

                int availablePoints = Integer.parseInt(loyalty.get("points").toString());
                Integer usePoints = order.getPointsUsed();

                if (usePoints != null && usePoints > 0 && availablePoints >= usePoints) {

                    double amount = order.getTotalAmount();
                    double finalAmount = amount - usePoints;

                    if (finalAmount < 0) {
                        finalAmount = 0;
                        usePoints = (int) amount;
                    }

                    order.setTotalAmount(finalAmount);

                    // 🔥 deduct from SAME SHOP
                    loyaltyClient.redeem(order.getUserId(), order.getShopId(), usePoints);
                }
            }

        } catch (Exception e) {
            // ignore
        }

        // 🔥 STEP 3: AUTO POINTS
        int earnedPoints = (int) (order.getTotalAmount() / 100);
        order.setEarnedPoints(earnedPoints);

        // SAVE
        Order saved = repo.save(order);

        // 🔥 STEP 4: ADD POINTS (SHOP-WISE)
        loyaltyClient.addPoints(
                order.getUserId(),
                order.getShopId(),
                order.getTotalAmount()
        );

        return saved;
    }

    public List<Order> getAll(){
        return repo.findAll();
    }

    public List<Order> getByUser(Long userId){
        return repo.findByUserId(userId);
    }

    public List<Order> getByShop(Long shopId){
        return repo.findByShopId(shopId);
    }
}