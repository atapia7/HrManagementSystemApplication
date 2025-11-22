package com.upc.hrsystem.application.HiringTeam.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class AddMemberCommand {
    Long teamId;
    Long userId;
}
