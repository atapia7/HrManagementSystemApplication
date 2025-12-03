package com.upc.hrsystem.application.academic.info.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class DeleteAcademicInfoCommand {
    Long academicInfoId;
}
