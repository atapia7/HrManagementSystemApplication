package com.upc.hrsystem.application.AcademicInfo.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class DeleteAcademicInfoCommand {
    Long academicInfoId;
}
