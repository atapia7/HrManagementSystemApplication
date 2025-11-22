package com.upc.hrsystem.application.JobOffer.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class AcceptOfferCommand {
    Long offerId;
    String candidateResponse;
}
