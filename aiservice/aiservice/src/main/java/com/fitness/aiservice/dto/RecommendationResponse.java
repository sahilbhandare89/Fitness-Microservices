package com.fitness.aiservice.dto;


import lombok.Data;

import java.util.List;

@Data
public class RecommendationResponse {

    private List<String> recoveryAdvice;

    private List<String> performanceAnalysis;

    private List<String> improvementSuggestions;

    private List<String> healthInsights;

    private List<String> safety;
}