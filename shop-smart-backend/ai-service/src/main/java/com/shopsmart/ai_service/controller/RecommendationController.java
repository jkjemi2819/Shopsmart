package com.shopsmart.ai_service.controller;

import com.shopsmart.ai_service.dto.RecommendationRequest;
import com.shopsmart.ai_service.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    @Autowired
    private RecommendationService service;

    @PostMapping
    public List<String> getRecommendations(@RequestBody RecommendationRequest request) {
        return service.recommend(request.getPurchasedItems());
    }
}