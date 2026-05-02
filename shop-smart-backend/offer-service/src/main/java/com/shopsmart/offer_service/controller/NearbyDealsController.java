package com.shopsmart.offer_service.controller;

import com.shopsmart.offer_service.service.NearbyDealsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/offers/nearby")
public class NearbyDealsController {

    @Autowired
    private NearbyDealsService service;

    @GetMapping
    public List<String> getNearbyDeals(@RequestParam String location) {
        return service.getNearbyDeals(location);
    }
}