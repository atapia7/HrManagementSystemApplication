package com.upc.hrsystem.infrastructure.DTOs.AppUser;

import com.upc.hrsystem.domain.enums.Gender;
import com.upc.hrsystem.domain.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppUserFilter {
    String email;
    String username;
    Gender gender;
    Role role;
    Boolean enabled;
}
