package com.upc.hrsystem.application.JobCategory.Command;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UpdateJobCategoryCommand {
    Long id;
    String name;
}
