package com.upc.hrsystem.application.job.posting.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class AddSkillCommand {
    Long jobPostingId;
    Long skillId;
}
