//package com.fitness.activityservice.services;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import org.springframework.web.reactive.function.client.WebClientException;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class UserValidationService {
//
//    private final WebClient userServiceWebClient;
//    public boolean validateUser(String userid){
//        log.info("Validating user id {}", userid);
//        try{
//            return userServiceWebClient.get()
//                    .uri("/api/user/{userid}/validate", userid)
//                    .retrieve()
//                    .bodyToMono(Boolean.class)
//                    .block();
//        }catch (WebClientException e){
//            e.printStackTrace();
//        }
//        return false;
//    }
//}
