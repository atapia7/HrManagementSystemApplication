package com.upc.hrsystem.application.Interview.Command;

import com.upc.hrsystem.domain.enums.InterviewType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class UpdateInterviewCommand {
    Long interviewId;
    LocalDateTime scheduledDate;
    String location;
    InterviewType interviewType;
    String notes;
    Boolean isCompleted;
    LocalDateTime completedDate;
    String feedback;
    Boolean notificationSent;
}

