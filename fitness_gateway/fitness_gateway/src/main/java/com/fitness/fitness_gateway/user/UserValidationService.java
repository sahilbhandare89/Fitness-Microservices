package com.fitness.fitness_gateway.user;//package com.fitness.activityservice.services;

import com.fitness.fitness_gateway.UserRequestdto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientException;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserValidationService {

    private final WebClient userServiceWebClient;

    public Mono<Boolean> validateUser(String userId) {

        log.info("Validating user id {}", userId);

        return userServiceWebClient.get()
                .uri("/api/user/{userid}/validate", userId)
                .retrieve()
                .bodyToMono(Boolean.class)
                .onErrorReturn(false);
    }

    public Mono<Void> registerUser(UserRequestdto request) {

        return userServiceWebClient.post()
                .uri("/api/user/register")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Void.class);
    }
}
