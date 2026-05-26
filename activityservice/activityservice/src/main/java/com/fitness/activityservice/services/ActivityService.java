package com.fitness.activityservice.services;

import com.fitness.activityservice.clients.UserClient;
import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.entity.Activity;
import com.fitness.activityservice.repo.ActivityRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ActivityService {

    private static final Logger logger = LoggerFactory.getLogger(ActivityService.class);

    @Autowired
    private ActivityRepo activityRepo;

    private final KafkaTemplate<String, Activity> kafkaTemplate;

    // -- While using web client -------------------------------------------
//    private final UserValidationService userValidationService;

    private final UserClient userClient;

    @Value("${kafka.topic.name}")
    private String topicName;

    public ActivityResponse createActivity(ActivityRequest activityRequest) {

        // -- using web-client -------------------------------------------------------
//         boolean isValidUser = userValidationService.validateUser(activityRequest.getUserId());
//         if (!isValidUser) {
//             throw new IllegalArgumentException("Invalid user ID: " + activityRequest.getUserId());
//         }


        // -- using open feign ----------------------------------------------------------
        ResponseEntity<Boolean> isValidUser = userClient.validateUser(activityRequest.getUserId());
        Boolean isValid = isValidUser.getBody();

        if (!isValid) {
             throw new IllegalArgumentException("Invalid user ID: " + activityRequest.getUserId());
         }

        if (activityRequest.getActivityType() == null) {
            throw new IllegalArgumentException("Activity type is required");
        }

        // -- Map request to entity -----------------------------------
        Activity activity = new Activity();
        activity.setUserId(activityRequest.getUserId());
        activity.setActivityType(activityRequest.getActivityType());
        activity.setDuration(activityRequest.getDuration());
        activity.setCaloriesBurned(activityRequest.getCaloriesBurned());
        activity.setAdditionalInfo(activityRequest.getAdditionalInfo());

        // Save entity
        Activity savedActivity = activityRepo.save(activity);
        log.info("Activity saved with ID: " + savedActivity.getId());
        try{
            log.info("Sending activity {} to Kafka topic {}", savedActivity.getId(), topicName);
            kafkaTemplate.send(topicName,savedActivity.getUserId(), savedActivity);
            
        }catch(Exception e){
            log.error("Error sending activity to Kafka", e);
        }


       log.info("Activity created successfully : " + savedActivity);

        // Map entity to response
        ActivityResponse response = new ActivityResponse();
        response.setId(savedActivity.getId());
        response.setUserId(savedActivity.getUserId());
        response.setActivityType(savedActivity.getActivityType());
        response.setDuration(savedActivity.getDuration());
        response.setCaloriesBurned(savedActivity.getCaloriesBurned());
        response.setAdditionalInfo(savedActivity.getAdditionalInfo());
        response.setCreatedAt(savedActivity.getCreatedAt());
        response.setUpdatedAt(savedActivity.getUpdatedAt());

        return response;
    }
}
