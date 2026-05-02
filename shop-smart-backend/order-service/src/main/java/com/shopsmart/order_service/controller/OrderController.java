package com.shopsmart.order_service.controller;

import com.shopsmart.order_service.model.Order;
import com.shopsmart.order_service.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    // ✅ CREATE
    @PostMapping
    public Order create(@RequestBody Order order){
        return service.create(order);
    }

    // ✅ GET ALL
    @GetMapping
    public List<Order> getAll(){
        return service.getAll();
    }

    // ✅ GET BY USER
    @GetMapping("/user/{userId}")
    public List<Order> getByUser(@PathVariable Long userId){
        return service.getByUser(userId);
    }

    // ✅ GET BY SHOP
    @GetMapping("/shop/{shopId}")
    public List<Order> getByShop(@PathVariable Long shopId){
        return service.getByShop(shopId);
    }
}