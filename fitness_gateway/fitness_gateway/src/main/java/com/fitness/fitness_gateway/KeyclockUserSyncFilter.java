package com.fitness.fitness_gateway;

import com.fitness.fitness_gateway.user.UserValidationService;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.text.ParseException;

@Slf4j
@Component
@RequiredArgsConstructor
public class KeyclockUserSyncFilter implements WebFilter {

    private final UserValidationService userValidationService;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String userId = exchange.getRequest().getHeaders().getFirst("X-User-id");
        String token = exchange.getRequest().getHeaders().getFirst("Authorization");

        // Null check the token before trying to parse it
        UserRequestdto requestDto = (token != null) ? getUserDetails(token) : null;

        if (userId == null && requestDto != null) {
            userId = requestDto.getKeyclockId();
        }

        if (userId != null && token != null && requestDto != null) {
            final String finalUserId = userId; // Required for lambda closure

            return userValidationService.validateUser(finalUserId)
                    .flatMap(exist -> {
                        if (!exist) {
                            log.info("User does not exist, registering user: {}", finalUserId);
                            return userValidationService.registerUser(requestDto);
                        } else {
                            log.info("User already exists: {}", finalUserId);
                            return Mono.empty(); // Returns Mono<Void> to signal completion
                        }
                    })
                    .then(Mono.defer(() -> {
                        // Mutate the request to add the X-User-id header for downstream services
                        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                                .header("X-User-id", finalUserId)
                                .build();

                        return chain.filter(exchange.mutate().request(mutatedRequest).build());
                    }));
        }

        return chain.filter(exchange);
    }

    private UserRequestdto getUserDetails(String token) {
        try {
            String tokenWithoutBearer = token.replace("Bearer", "").trim();
            SignedJWT signedJWT = SignedJWT.parse(tokenWithoutBearer);
            JWTClaimsSet jwtClaimsSet = signedJWT.getJWTClaimsSet();

            // Debug line to see exactly what claims Keycloak is sending you
            log.info("JWT Claims available: {}", jwtClaimsSet.getClaims());

            UserRequestdto userRequestdto = new UserRequestdto();
            userRequestdto.setEmail(jwtClaimsSet.getStringClaim("email"));
            userRequestdto.setKeyclockId(jwtClaimsSet.getStringClaim("sub"));
            userRequestdto.setFirstName(jwtClaimsSet.getStringClaim("given_name"));
            userRequestdto.setLastName(jwtClaimsSet.getStringClaim("family_name"));
            userRequestdto.setPassword("password");

            return userRequestdto;

        } catch (ParseException e) {
            log.error("Failed to parse JWT token", e);
            throw new RuntimeException("Invalid token format", e);
        }
    }
}