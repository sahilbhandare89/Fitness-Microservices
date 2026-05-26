package com.fitness.aiservice.model;

import lombok.Builder;
import lombok.Data;
import org.apache.commons.lang3.Strings;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "recommendations")
@Data
@Builder
public class Recommendation {

    @Id
    private String id;
    private String userId;
    private String activityId;
    private String recommendationid;
    private List<String> recoveryAdvice;
    private List<String> performanceAnalysis;
    private List<String> improvementSuggestions;
    private List<String> healthInsights;
    private List<String> safety;

    @CreatedDate
    private LocalDateTime createdAt;
}
