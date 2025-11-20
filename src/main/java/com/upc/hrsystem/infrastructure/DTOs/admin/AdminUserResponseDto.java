package com.upc.hrsystem.infrastructure.DTOs.admin;

import com.upc.hrsystem.domain.enums.Gender;
import com.upc.hrsystem.domain.enums.Role;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AdminUserResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private String username;
    private String phoneNumber;
    private Gender gender;
    private Role role;
    private boolean status;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
