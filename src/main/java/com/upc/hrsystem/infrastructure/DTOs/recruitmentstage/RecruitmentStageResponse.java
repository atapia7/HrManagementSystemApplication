package com.upc.hrsystem.infrastructure.DTOs.recruitmentstage;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecruitmentStageResponse {
    private Long id;
    private String name;
    private String description;
    private Integer orderIndex;
    private Integer estimatedDurationDays;
    private Long jobPostingId;
    private String jobPostingTitle;
    private Long previousStageId;
    private String previousStageName;
    private Long nextStageId;
    private String nextStageName;
    private boolean isRequired;
    private boolean isActive;
    private Long createdByUserId;
    private String createdByUserName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
