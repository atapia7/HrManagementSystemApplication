package com.upc.hrsystem.application.JobPosting.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class ReactivateJobPostingCommand {
    Long jobPostingId;
}
