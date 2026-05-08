package com.shopsmart.ai_service.dto;

public class TierResponse {
    private int points;
    private String tier;

    public TierResponse(int points, String tier) {
        this.points = points;
        this.tier = tier;
    }

    public int getPoints() { return points; }
    public String getTier() { return tier; }
}
