package com.upc.hrsystem.application.application.document.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class MarkAsReviewedCommand {
    Long documentId;
}
