package com.fitness.aiservice.services;

import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private static final Logger logger = LoggerFactory.getLogger(RecommendationService.class);

    private final RecommendationRepository recommendationRepository;


    public List<Recommendation> getRecommendations(String userId) {
        return recommendationRepository.findByUserId(userId);
    }

    public Recommendation getActivityRecommendation(String activityId) {
        try {
            return recommendationRepository.findByActivityId(activityId);
        } catch (Exception e) {
            logger.error("Error retrieving recommendation for activityId: {}", activityId, e);
            throw new RuntimeException("Failed to retrieve recommendation for activityId: " + activityId, e);
        }
    }
}
