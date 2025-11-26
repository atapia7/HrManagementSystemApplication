package com.upc.hrsystem.infrastructure.DTOs.JobCategory;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobCategoryFilter {
    String name;
    boolean isactive;
}
