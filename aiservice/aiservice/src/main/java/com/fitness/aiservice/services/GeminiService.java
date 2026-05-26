package com.fitness.aiservice.services;

import com.fitness.aiservice.clients.GeminiClient;
import com.fitness.aiservice.dto.GeminiRequest;
import com.fitness.aiservice.dto.GeminiResponse;
import com.fitness.aiservice.model.Activity;
import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class GeminiService {

    private final GeminiClient geminiClient;
    private final RecommendationRepository recommendationRepository;

    public Recommendation generateInsights(Activity activity) {

        log.info("Generating insights for activity: {}", activity);

        String prompt = buildPrompt(activity);
        log.debug("Built prompt: {}", prompt);

        GeminiRequest request = new GeminiRequest(
                List.of(new GeminiRequest.Content(
                        List.of(new GeminiRequest.Part(prompt))
                ))
        );

        log.info("Sending request to Gemini");
        GeminiResponse response = geminiClient.generateContent(request);

        if (response.getCandidates() == null || response.getCandidates().isEmpty()) {
            log.error("No candidates in Gemini response");
            throw new RuntimeException("No response from Gemini");
        }

        String insights = response.getCandidates()
                .get(0)
                .getContent()
                .getParts()
                .get(0)
                .getText();

        log.info("Raw insights from Gemini: {}", insights);

        Recommendation recommendation = parseAndBuildRecommendation(insights, activity);
        Recommendation saved = recommendationRepository.save(recommendation);

        log.info("Saved recommendation with id: {}", saved.getId());
        return saved;
    }

    /**
     * Parses the numbered sections from Gemini's plain-text response
     * and maps them to the Recommendation model fields.
     *
     * Expected format:
     * 1. Recovery advice
     * 2. Performance analysis
     * 3. Improvement suggestions
     * 4. Health insights
     * 5. Safety
     */
    private Recommendation parseAndBuildRecommendation(String insights, Activity activity) {
        return Recommendation.builder()
                .userId(activity.getUserId())
                .activityId(activity.getId())
                .recoveryAdvice(extractSection(insights, 1))
                .performanceAnalysis(extractSection(insights, 2))
                .improvementSuggestions(extractSection(insights, 3))
                .healthInsights(extractSection(insights, 4))
                .safety(extractSection(insights, 5))
                .build();
    }

    /**
     * Extracts bullet lines from a numbered section.
     *
     * Matches everything between "N." and the next section header "N+1."
     * or end of string, then splits on newlines / bullet markers.
     */
    private List<String> extractSection(String text, int sectionNumber) {
        // Regex: match from "sectionNumber." up to the next number heading or end
        String nextSection = (sectionNumber < 5) ? String.valueOf(sectionNumber + 1) : "$";
        String patternStr = sectionNumber + "\\.(.*?)" +
                (sectionNumber < 5 ? "(?=" + (sectionNumber + 1) + "\\.)" : "$");

        Pattern pattern = Pattern.compile(patternStr, Pattern.DOTALL | Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(text);

        if (!matcher.find()) {
            log.warn("Section {} not found in Gemini response", sectionNumber);
            return List.of();
        }

        String sectionContent = matcher.group(1).trim();

        // Split on newlines, strip bullet markers (-, *, •), and blank lines
        return Arrays.stream(sectionContent.split("\\r?\\n"))
                .map(line -> line.replaceAll("^[\\s\\-*•]+", "").trim())
                .filter(line -> !line.isBlank())
                .collect(Collectors.toList());
    }

    private String buildPrompt(Activity activity) {
        return """
                Analyze this fitness activity and respond ONLY using this exact numbered format.
                Each point should be a separate line starting with a dash (-).

                Activity Type: %s
                Duration: %d minutes
                Calories Burned: %d
                Additional Info: %s

                1. Recovery advice
                2. Performance analysis
                3. Improvement suggestions
                4. Health insights
                5. Safety
                """
                .formatted(
                        activity.getActivityType(),
                        activity.getDuration(),
                        activity.getCaloriesBurned(),
                        activity.getAdditionalInfo()
                );
    }
}