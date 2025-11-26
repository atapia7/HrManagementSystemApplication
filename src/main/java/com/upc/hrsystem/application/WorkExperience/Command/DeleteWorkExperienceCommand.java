package com.upc.hrsystem.application.WorkExperience.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class DeleteWorkExperienceCommand {
    Long workExperienceId;
}
