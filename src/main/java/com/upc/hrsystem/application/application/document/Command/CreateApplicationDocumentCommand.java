package com.upc.hrsystem.application.application.document.Command;

import com.upc.hrsystem.domain.enums.DocumentType;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateApplicationDocumentCommand {
    Long applicationId;
    DocumentType documentType;
    String fileName;
    String filePath;
    String fileUrl;
    Long fileSizeBytes;
    String mimeType;
    Boolean isMainCV;
    String fileHash;
    Long uploadedById;
}
