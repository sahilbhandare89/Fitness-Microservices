package com.fitness.activityservice.dto;

import com.fitness.activityservice.entity.ActivityType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data   // covers @Getter, @Setter, @ToString, @EqualsAndHashCode — nothing else needed
public class ActivityRequest {

    @NotBlank(message = "userId is required")
    private String userId;

    @NotNull(message = "activityType is required")
    private ActivityType activityType;

    @NotBlank(message = "activityName is required")
    private String activityName;

    @NotNull(message = "duration is required")
    @Positive(message = "duration must be greater than 0")
    private Integer duration;

    @NotNull(message = "caloriesBurned is required")
    @Positive(message = "caloriesBurned must be greater than 0")
    private Integer caloriesBurned;

    @NotNull(message = "startTime is required")
    private LocalDateTime startTime;

    private LocalDateTime endTime;          // optional — activity may still be ongoing

    private Map<String, Object> additionalInfo;  // optional
}