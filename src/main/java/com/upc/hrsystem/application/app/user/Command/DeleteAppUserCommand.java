package com.upc.hrsystem.application.app.user.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class DeleteAppUserCommand {
    Long userId;
}
