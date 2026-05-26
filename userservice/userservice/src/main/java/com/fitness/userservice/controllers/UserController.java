package com.fitness.userservice.controllers;

import com.fitness.userservice.dto.UserRequestdto;
import com.fitness.userservice.dto.UserResponsedto;
import com.fitness.userservice.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponsedto> registerUser(
            @RequestBody UserRequestdto userRequestdto) {

        return ok(userService.registerUser(userRequestdto));
    }

    @GetMapping
    public ResponseEntity<List<UserResponsedto>> getAllUsers() {

        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{userid}/validate")
    public ResponseEntity<Boolean> validateUser(@PathVariable String userid) {
        log.info("Validating user id {}", userid);
        return ok(userService.validateUser(userid));
    }

}