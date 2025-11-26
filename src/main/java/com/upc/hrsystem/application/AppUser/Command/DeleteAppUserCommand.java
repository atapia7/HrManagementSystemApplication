package com.upc.hrsystem.application.AppUser.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class DeleteAppUserCommand {
    Long userId;
}
