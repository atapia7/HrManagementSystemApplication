package com.upc.hrsystem.application.job.offer.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class StartNegotiationCommand {
    Long offerId;
}
