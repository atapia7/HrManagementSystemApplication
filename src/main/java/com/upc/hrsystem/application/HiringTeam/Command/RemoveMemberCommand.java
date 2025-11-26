package com.upc.hrsystem.application.HiringTeam.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class RemoveMemberCommand {
    Long teamId;
    Long userId;
}
