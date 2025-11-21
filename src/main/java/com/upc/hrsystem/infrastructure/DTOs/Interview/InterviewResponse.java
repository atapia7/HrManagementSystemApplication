package com.upc.hrsystem.infrastructure.DTOs.Interview;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.enums.InterviewType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class InterviewResponse {
    Long id;
    Long advertisementAppUserId;
    Long advertisementId;
    Long appUserId;
    String appUserName;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime scheduledDate;

    Long interviewerId;
    String interviewerName;
    String location;
    InterviewType interviewType;
    String notes;
    Boolean isCompleted;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime completedDate;

    String feedback;
    Boolean notificationSent;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updateAt;

    public static InterviewResponse from(Interview interview) {
        return InterviewResponse.builder()
                .id(interview.getId())
                .advertisementAppUserId(interview.getAdvertisementAppUser() != null ? interview.getAdvertisementAppUser().getId() : null)
                .advertisementId(interview.getAdvertisementAppUser() != null && interview.getAdvertisementAppUser().getAdvertisement() != null ? 
                    interview.getAdvertisementAppUser().getAdvertisement().getId() : null)
                .appUserId(interview.getAdvertisementAppUser() != null && interview.getAdvertisementAppUser().getAppUser() != null ? 
                    interview.getAdvertisementAppUser().getAppUser().getId() : null)
                .appUserName(interview.getAdvertisementAppUser() != null && interview.getAdvertisementAppUser().getAppUser() != null ? 
                    interview.getAdvertisementAppUser().getAppUser().getFirstName() + " " + interview.getAdvertisementAppUser().getAppUser().getLastName() : null)
                .scheduledDate(interview.getScheduledDate())
                .interviewerId(interview.getInterviewer() != null ? interview.getInterviewer().getId() : null)
                .interviewerName(interview.getInterviewer() != null ? 
                    interview.getInterviewer().getFirstName() + " " + interview.getInterviewer().getLastName() : null)
                .location(interview.getLocation())
                .interviewType(interview.getInterviewType())
                .notes(interview.getNotes())
                .isCompleted(interview.getIsCompleted())
                .completedDate(interview.getCompletedDate())
                .feedback(interview.getFeedback())
                .notificationSent(interview.getNotificationSent())
                .createAt(interview.getCreateAt())
                .updateAt(interview.getUpdateAt())
                .build();
    }
}

