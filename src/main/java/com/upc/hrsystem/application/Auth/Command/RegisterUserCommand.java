package com.upc.hrsystem.application.Auth.Command;

import com.upc.hrsystem.domain.enums.Gender;
import com.upc.hrsystem.domain.enums.Role;
import lombok.Builder;
import lombok.Value;
@Value
@Builder
public class RegisterUserCommand {
    String email;
    String password;
    String firstName;
    String lastName;
    Gender gender;
    String identifier;
    String phone;
}