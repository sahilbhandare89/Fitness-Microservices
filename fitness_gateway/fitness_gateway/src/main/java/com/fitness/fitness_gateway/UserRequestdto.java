package com.fitness.fitness_gateway;

import jakarta.persistence.Column;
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
    private String firstName;
    private String lastName;
    @Column(name = "keyclock_id") // This matches the database column name exactly
    private String keyclockId;    // This matches your application property
    @NotNull
    @NumberFormat(style=NumberFormat.Style.NUMBER)
    private String phoneNumber;
}
