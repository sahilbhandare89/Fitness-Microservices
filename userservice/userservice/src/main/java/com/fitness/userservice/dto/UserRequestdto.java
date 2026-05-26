package com.fitness.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.NumberFormat;

@Data
public class UserRequestdto {

    @NotNull
    @Email
    private String email;
    private String password;
    private String keyclockId;
    private String firstName;
    private String lastName;
    @NotNull
    @NumberFormat(style=NumberFormat.Style.NUMBER)
    private String phoneNumber;
}
