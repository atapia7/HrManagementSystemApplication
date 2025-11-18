package com.upc.hrsystem.infrastructure.DTOs.AppUser;

import com.upc.hrsystem.domain.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAppUserRequest {
    @NotBlank
    @Size(max = 50)
    private String firstName;

    @NotBlank @Size(max = 50)
    private String lastName;

    @NotBlank @Size(max = 300)
    private String username;

    @NotBlank @Size(min = 8, max = 50)
    private String password;

    @Email
    @NotBlank @Size(max = 100)
    private String email;

    @NotBlank
    private String phoneNumber;

    @NotNull
    private Gender gender;

    private LocalDate birthDate;
    private String address;
    private String identificationNumber;
}
