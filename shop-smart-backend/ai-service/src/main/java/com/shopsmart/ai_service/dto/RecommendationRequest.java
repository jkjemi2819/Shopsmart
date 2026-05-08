package com.shopsmart.ai_service.dto;

import lombok.Data;
import java.util.List;

@Data
public class RecommendationRequest {

    private Long userId;
    private List<String> purchasedItems;
}