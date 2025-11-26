package com.upc.hrsystem.application.JobOffer;

import com.upc.hrsystem.application.JobOffer.Command.StartNegotiationCommand;
import com.upc.hrsystem.domain.entity.JobOffer;
import com.upc.hrsystem.domain.repository.JobOfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class StartNegotiationCommandHandler {
    private final JobOfferRepository repository;

    public void handle(StartNegotiationCommand cmd) {
        JobOffer offer = repository.findById(cmd.getOfferId())
                .orElseThrow(() -> new IllegalArgumentException("Job offer not found with id: " + cmd.getOfferId()));

        offer.startNegotiation();

        repository.save(offer);
    }
}
