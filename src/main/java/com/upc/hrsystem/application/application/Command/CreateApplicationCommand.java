package com.upc.hrsystem.application.application.Command;

import com.upc.hrsystem.domain.enums.ApplicationSource;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateApplicationCommand {
    Long jobPostingId;
    Long appUserId;
    ApplicationSource source;
    String coverLetter;
    String cvPath;
    Integer yearsOfExperience;
}
