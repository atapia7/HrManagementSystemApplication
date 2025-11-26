package com.upc.hrsystem.infrastructure.DTOs.ApplicationDocument;

import com.upc.hrsystem.domain.enums.DocumentType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateApplicationDocumentRequest {
    @NotNull(message = "Application ID is required")
    private Long applicationId;

    @NotNull(message = "Document type is required")
    private DocumentType documentType;

    @NotBlank(message = "File name is required")
    @Size(max = 255, message = "File name must not exceed 255 characters")
    private String fileName;

    @NotBlank(message = "File path is required")
    @Size(max = 500, message = "File path must not exceed 500 characters")
    private String filePath;

    @Size(max = 500, message = "File URL must not exceed 500 characters")
    private String fileUrl;

    @NotNull(message = "File size is required")
    @Min(value = 1, message = "File size must be greater than 0")
    private Long fileSizeBytes;

    @Size(max = 100, message = "MIME type must not exceed 100 characters")
    private String mimeType;

    private Boolean isMainCV;

    @Size(max = 64, message = "File hash must not exceed 64 characters")
    private String fileHash;

    private Long uploadedById;
}
