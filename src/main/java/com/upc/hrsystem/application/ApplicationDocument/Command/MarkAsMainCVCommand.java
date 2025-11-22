package com.upc.hrsystem.application.ApplicationDocument.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class MarkAsMainCVCommand {
    Long documentId;
}
