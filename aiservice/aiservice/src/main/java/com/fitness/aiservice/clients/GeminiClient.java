package com.fitness.aiservice.clients;

import com.fitness.aiservice.dto.GeminiRequest;
import com.fitness.aiservice.dto.GeminiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "gemini-client",
        url = "https://generativelanguage.googleapis.com")
public interface GeminiClient {

    @PostMapping(value = "/v1beta/models/gemini-2.5-flash:generateContent?key=${gemini.api.key}",
                consumes = "application/json")
    GeminiResponse generateContent(
            @RequestBody GeminiRequest geminiRequest
    );

}
