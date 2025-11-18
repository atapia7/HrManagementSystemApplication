package com.upc.hrsystem.application.AppUser.Command;

import com.upc.hrsystem.domain.enums.Gender;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class UpdateAppUserCommand {
    Long userId;
    String firstName;
    String lastName;
    Gender gender;
    LocalDate birthDate;
    String identificationNumber;
    String email;
    String phoneNumber;
    String address;
}
