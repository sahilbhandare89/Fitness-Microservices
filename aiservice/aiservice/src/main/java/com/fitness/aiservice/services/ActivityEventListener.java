package com.fitness.aiservice.services;

import com.fitness.aiservice.model.Activity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityEventListener {

    private final GeminiService geminiService;

    @KafkaListener(
            topics = "${kafka.topic.name}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void processActivity(Activity activity) {

        log.info("Processing activity for user: {}", activity.getUserId());

        try {
            geminiService.generateInsights(activity);

            log.info(
                    "AI recommendations generated successfully for activity: {}",
                    activity.getId()
            );
        } catch (Exception e) {
            log.error(
                    "Failed to generate recommendations for activity: {}",
                    activity.getId(), e
            );
        }
    }
}
