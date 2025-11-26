package com.upc.hrsystem.infrastructure.DTOs.ApplicationStatusHistory;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.ApplicationStatusHistory;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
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
public class ApplicationStatusHistoryResponse {
    private Long id;
    private Long applicationId;
    private String applicantName;
    private String jobPostingTitle;
    private ApplicationStatus fromStatus;
    private ApplicationStatus toStatus;
    private String reason;
    private String comments;
    private Long changedByUserId;
    private String changedByName;
    private Long recruitmentStageId;
    private String recruitmentStageName;
    private boolean isAutomated;
    private boolean isProgression;
    private boolean isRegression;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime changedAt;
    
    private String changedAtFormatted;

    public static ApplicationStatusHistoryResponse fromEntity(ApplicationStatusHistory entity) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        return ApplicationStatusHistoryResponse.builder()
                .id(entity.getId())
                .applicationId(entity.getApplication().getId())
                .applicantName(entity.getApplication().getAppUser().getFirstName() + " " + 
                        entity.getApplication().getAppUser().getLastName())
                .jobPostingTitle(entity.getApplication().getJobPosting().getTitle())
                .fromStatus(entity.getFromStatus())
                .toStatus(entity.getToStatus())
                .reason(entity.getReason())
                .comments(entity.getComments())
                .changedByUserId(entity.getChangedBy() != null ? entity.getChangedBy().getId() : null)
                .changedByName(entity.getChangedBy() != null ? 
                        entity.getChangedBy().getFirstName() + " " + entity.getChangedBy().getLastName() : "System")
                .recruitmentStageId(entity.getRecruitmentStage() != null ? 
                        entity.getRecruitmentStage().getId() : null)
                .recruitmentStageName(entity.getRecruitmentStage() != null ? 
                        entity.getRecruitmentStage().getName() : null)
                .isAutomated(entity.isAutomated())
                .isProgression(entity.isStatusProgression())
                .isRegression(entity.isStatusRegression())
                .changedAt(entity.getChangedAt())
                .changedAtFormatted(entity.getChangedAt() != null ? 
                        entity.getChangedAt().format(formatter) : null)
                .build();
    }
}
