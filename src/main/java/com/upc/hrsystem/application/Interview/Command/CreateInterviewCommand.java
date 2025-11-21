package com.upc.hrsystem.application.Interview.Command;

import com.upc.hrsystem.domain.enums.InterviewType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class CreateInterviewCommand {
    Long advertisementAppUserId;
    LocalDateTime scheduledDate;
    Long interviewerId;
    String location;
    InterviewType interviewType;
    String notes;
}

