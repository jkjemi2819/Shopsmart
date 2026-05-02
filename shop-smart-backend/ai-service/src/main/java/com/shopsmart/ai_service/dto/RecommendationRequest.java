package com.shopsmart.ai_service.dto;

import lombok.Data;
import java.util.List;

@Data
public class RecommendationRequest {

    private List<String> purchasedItems;
}