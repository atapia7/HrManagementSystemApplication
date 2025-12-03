package com.upc.hrsystem.application.job.category.Command;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateJobCategoryCommand {
    String name;
    String description;
}
