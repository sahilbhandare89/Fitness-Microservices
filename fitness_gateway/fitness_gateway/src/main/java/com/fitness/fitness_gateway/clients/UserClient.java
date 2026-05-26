//package com.fitness.fitness_gateway.clients;
//
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import reactor.core.publisher.Mono;
//
//@FeignClient(name = "USER-SERVICE")
//public interface UserClient {
//    @GetMapping("/api/user/{userid}/validate")
//    public ResponseEntity<Boolean> validateUser(@PathVariable String userid);
//}
