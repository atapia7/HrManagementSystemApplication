package com.upc.hrsystem.infrastructure.DTOs.ApplicationDocument;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateApplicationDocumentRequest {
    @Size(max = 255, message = "File name must not exceed 255 characters")
    private String fileName;

    @Size(max = 500, message = "File path must not exceed 500 characters")
    private String filePath;

    @Size(max = 500, message = "File URL must not exceed 500 characters")
    private String fileUrl;

    @Min(value = 1, message = "File size must be greater than 0")
    private Long fileSizeBytes;

    @Size(max = 100, message = "MIME type must not exceed 100 characters")
    private String mimeType;
}
