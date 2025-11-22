package com.upc.hrsystem.application.JobCategory.Command;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class UpdateJobCategoryCommand {
    Long categoryId;
    String name;
    String description;
    Boolean isActive;
}
