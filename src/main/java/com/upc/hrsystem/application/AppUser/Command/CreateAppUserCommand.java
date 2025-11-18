package com.upc.hrsystem.application.AppUser.Command;

import com.upc.hrsystem.domain.enums.Gender;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class CreateAppUserCommand {
    String firstName;
    String lastName;
    String username;
    String password;
    String email;
    String phoneNumber;
    Gender gender;
    LocalDate birthDate;
    String address;
    String identificationNumber;
}
