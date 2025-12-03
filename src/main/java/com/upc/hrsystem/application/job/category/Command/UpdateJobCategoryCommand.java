package com.upc.hrsystem.application.job.category.Command;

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
