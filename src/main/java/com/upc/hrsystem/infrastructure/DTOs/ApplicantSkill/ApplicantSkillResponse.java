package com.upc.hrsystem.infrastructure.DTOs.ApplicantSkill;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicantSkillResponse {
    private Long id;
    private Long applicantId;
    private String applicantName;
    private Long skillId;
    private String skillName;
    private String skillCategory;
    private ProficiencyLevel proficiencyLevel;
    private Integer yearsOfExperience;
    private boolean isVerified;
    private String verificationMethod;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime verifiedAt;
    
    private String verifiedAtFormatted;
    private String notes;
    private boolean isFeatured;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
    
    private String createdAtFormatted;
    private String updatedAtFormatted;

    public static ApplicantSkillResponse fromEntity(ApplicantSkill entity) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        return ApplicantSkillResponse.builder()
                .id(entity.getId())
                .applicantId(entity.getApplicant().getId())
                .applicantName(entity.getApplicant().getFirstName() + " " + entity.getApplicant().getLastName())
                .skillId(entity.getSkill().getId())
                .skillName(entity.getSkill().getName())
                .skillCategory(entity.getSkill().getRelatedJobCategory() != null 
                        ? entity.getSkill().getRelatedJobCategory().getName() 
                        : null)
                .proficiencyLevel(entity.getProficiencyLevel())
                .yearsOfExperience(entity.getYearsOfExperience())
                .isVerified(entity.isVerified())
                .verificationMethod(entity.getVerificationMethod())
                .verifiedAt(entity.getVerifiedAt())
                .verifiedAtFormatted(entity.getVerifiedAt() != null 
                        ? entity.getVerifiedAt().format(formatter) 
                        : null)
                .notes(entity.getNotes())
                .isFeatured(entity.isFeatured())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .createdAtFormatted(entity.getCreatedAt() != null 
                        ? entity.getCreatedAt().format(formatter) 
                        : null)
                .updatedAtFormatted(entity.getUpdatedAt() != null 
                        ? entity.getUpdatedAt().format(formatter) 
                        : null)
                .build();
    }
}
