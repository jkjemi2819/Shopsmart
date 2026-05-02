package com.shopsmart.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "SHOP-SERVICE")
public interface ShopClient {

    @GetMapping("/shops/{id}")
    Object getShop(@PathVariable("id") Long id);
}