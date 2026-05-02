package com.shopsmart.order_service.service;

import com.shopsmart.order_service.client.*;
import com.shopsmart.order_service.model.Order;
import com.shopsmart.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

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

    // ✅ CREATE ORDER
    public Order create(Order order){

        // Validate user & shop
        userClient.getUser(order.getUserId());
        shopClient.getShop(order.getShopId());

        order.setCreatedAt(LocalDateTime.now());

        Order saved = repo.save(order);

        // ✅ Call loyalty-service (NEW FLOW)
        loyaltyClient.addPoints(
                order.getUserId(),
                order.getShopId(),
                order.getTotalAmount()
        );

        return saved;
    }

    // ✅ GET ALL
    public List<Order> getAll(){
        return repo.findAll();
    }

    // ✅ GET BY USER
    public List<Order> getByUser(Long userId){
        return repo.findByUserId(userId);
    }

    // ✅ GET BY SHOP
    public List<Order> getByShop(Long shopId){
        return repo.findByShopId(shopId);
    }
}