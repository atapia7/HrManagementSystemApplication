package com.upc.hrsystem.infrastructure.DTOs.Interview;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleInterviewResponse {
    private Long interviewId;
    private Long applicationId;
    private String candidateName;
    private String candidateEmail;
    private String jobTitle;
    private String interviewDate;
    private String interviewTime;
    private String meetingLink;
    private String interviewerName;
}

