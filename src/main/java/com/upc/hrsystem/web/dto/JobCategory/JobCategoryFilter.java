package com.upc.hrsystem.web.dto.JobCategory;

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
