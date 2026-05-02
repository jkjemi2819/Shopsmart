package com.shopsmart.ai_service.controller;

import com.shopsmart.ai_service.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService service;

    @GetMapping("/nudge")
    public String getNudge(@RequestParam String customerName,
                           @RequestParam int daysSinceLastPurchase) {

        return service.generateNudge(customerName, daysSinceLastPurchase);
    }
}