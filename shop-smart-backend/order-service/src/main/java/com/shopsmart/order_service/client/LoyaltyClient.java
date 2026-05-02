package com.shopsmart.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "LOYALTY-SERVICE")
public interface LoyaltyClient {

    @PostMapping("/loyalty/add")
    void addPoints(@RequestParam Long userId,
                   @RequestParam Long shopId,
                   @RequestParam double purchaseAmount);
}