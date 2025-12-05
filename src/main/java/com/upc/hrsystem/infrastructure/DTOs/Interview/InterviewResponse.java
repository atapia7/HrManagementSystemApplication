package com.upc.hrsystem.infrastructure.DTOs.Interview;

import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.enums.InterviewStatus;
import com.upc.hrsystem.domain.enums.InterviewType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterviewResponse {
    private Long id;
    private Long applicationId;
    private Long candidateId;
    private String candidateName;
    private String candidateEmail;
    private Long jobPostingId;
    private String jobTitle;
    private Long interviewerId;
    private String interviewerName;
    private LocalDateTime scheduledDate;
    private Integer durationMinutes;
    private String location;
    private String meetingLink;
    private InterviewType interviewType;
    private InterviewStatus status;
    private String notes;
    private String feedback;
    private Integer rating;
    private LocalDateTime completedDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static InterviewResponse from(Interview interview) {
        return InterviewResponse.builder()
                .id(interview.getId())
                .applicationId(interview.getApplication().getId())
                .candidateId(interview.getApplication().getAppUser().getId())
                .candidateName(interview.getApplication().getAppUser().getFirstName() + " " + interview.getApplication().getAppUser().getLastName())
                .candidateEmail(interview.getApplication().getAppUser().getEmail())
                .jobPostingId(interview.getApplication().getJobPosting().getId())
                .jobTitle(interview.getApplication().getJobPosting().getTitle())
                .interviewerId(interview.getInterviewer().getId())
                .interviewerName(interview.getInterviewer().getFirstName() + " " + interview.getInterviewer().getLastName())
                .scheduledDate(interview.getScheduledDate())
                .durationMinutes(interview.getDurationMinutes())
                .location(interview.getLocation())
                .meetingLink(interview.getMeetingLink())
                .interviewType(interview.getInterviewType())
                .status(interview.getStatus())
                .notes(interview.getNotes())
                .feedback(interview.getFeedback())
                .rating(interview.getRating())
                .completedDate(interview.getCompletedDate())
                .createdAt(interview.getCreatedAt())
                .updatedAt(interview.getUpdatedAt())
                .build();
    }
}

