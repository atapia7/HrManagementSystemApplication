package com.upc.hrsystem.application.app.user.Command;

import com.upc.hrsystem.domain.enums.Gender;
import com.upc.hrsystem.domain.enums.Role;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;
import java.util.Set;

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
    String bio;
    Set<Role> roles;
}
