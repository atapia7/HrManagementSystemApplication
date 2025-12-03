package com.upc.hrsystem.application.work.experience.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

import java.time.LocalDate;

@Value
@AllArgsConstructor
public class MarkAsEndedCommand {
    Long workExperienceId;
    LocalDate endDate;
}
