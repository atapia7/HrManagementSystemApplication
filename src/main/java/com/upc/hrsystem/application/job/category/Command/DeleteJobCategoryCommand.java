package com.upc.hrsystem.application.job.category.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class DeleteJobCategoryCommand {
    Long categoryId;
}
