package com.upc.hrsystem.infrastructure.DTOs.admin;
import com.upc.hrsystem.domain.enums.Gender;
import com.upc.hrsystem.domain.enums.Role;
import lombok.Data;

@Data
public class AdminUserRequestDto {
    private String firstName;
    private String lastName;
    private String email;
    private String username;
    private String password;      // ⚠️ solo en create/update
    private String phoneNumber;
    private Gender gender;
    private Role role;
    private String identificationNumber;
    private String address;
}
