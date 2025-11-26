package com.upc.hrsystem.application.Application.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class DeleteApplicationCommand {
    Long applicationId;
}
