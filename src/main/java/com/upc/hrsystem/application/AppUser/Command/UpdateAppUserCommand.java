package com.upc.hrsystem.application.AppUser.Command;

import com.upc.hrsystem.domain.enums.Gender;
import com.upc.hrsystem.domain.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;
import java.util.Set;

@Value
@Builder
@AllArgsConstructor
public class UpdateAppUserCommand {
    Long userId;
    String firstName;
    String lastName;
    String phoneNumber;
    Gender gender;
    LocalDate birthDate;
    String address;
    String identificationNumber;
    String bio;
    String profilePicturePath;
    Boolean enabled;
    Set<Role> roles;
    String email;
    String username;
}
