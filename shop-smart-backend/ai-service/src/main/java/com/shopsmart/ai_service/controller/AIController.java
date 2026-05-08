package com.shopsmart.ai_service.controller;

import com.shopsmart.ai_service.dto.RecommendationRequest;
import com.shopsmart.ai_service.service.AIService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AIController {

    private final AIService service;

    // ✅ Constructor Injection (BEST PRACTICE)
    public AIController(AIService service) {
        this.service = service;
    }

    // ✅ RECOMMENDATION API
    @PostMapping("/recommend")
    public ResponseEntity<List<String>> recommend(@RequestBody RecommendationRequest request){

        List<String> response = service.getRecommendations(
                request.getUserId(),
                request.getPurchasedItems()
        );

        return ResponseEntity.ok(response);
    }

    // ✅ ENGAGEMENT API
    @GetMapping("/engagement/{userId}")
    public ResponseEntity<Map<String, String>> engagement(@PathVariable Long userId){

        Map<String, String> response = service.getEngagement(userId);

        return ResponseEntity.ok(response);
    }
}