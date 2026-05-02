package com.shopsmart.ai_service.controller;

import com.shopsmart.ai_service.dto.RecommendationRequest;
import com.shopsmart.ai_service.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ai")
public class AIController {

    @Autowired
    private AIService service;

    // ✅ GET RECOMMENDATIONS
    @PostMapping("/recommend")
    public List<String> recommend(@RequestBody RecommendationRequest request){
        return service.getRecommendations(request.getPurchasedItems());
    }
}