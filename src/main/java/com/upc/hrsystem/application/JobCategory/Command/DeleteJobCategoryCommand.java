package com.upc.hrsystem.application.JobCategory.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class DeleteJobCategoryCommand {
    Long categoryId;
}
