package com.shopsmart.analytics_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(name = "OFFER-SERVICE")
public interface OfferClient {

    @GetMapping("/offers/personalized")
    Map<String, Object> getPersonalizedOffer(
            @RequestParam Long userId,
            @RequestParam Long shopId
    );
}