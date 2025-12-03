package com.upc.hrsystem.application.application.document.Command;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class UpdateApplicationDocumentCommand {
    Long documentId;
    String fileName;
    String filePath;
    String fileUrl;
    Long fileSizeBytes;
    String mimeType;
}
