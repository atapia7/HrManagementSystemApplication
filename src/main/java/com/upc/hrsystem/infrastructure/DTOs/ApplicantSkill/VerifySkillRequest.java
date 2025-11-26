package com.upc.hrsystem.infrastructure.DTOs.ApplicantSkill;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VerifySkillRequest {
    
    @NotBlank(message = "Verification method is required")
    @Size(max = 200, message = "Verification method must not exceed 200 characters")
    private String verificationMethod;
}
