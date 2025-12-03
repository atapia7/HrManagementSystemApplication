package com.upc.hrsystem.application.job.offer;

import com.upc.hrsystem.application.job.offer.Command.RejectOfferCommand;
import com.upc.hrsystem.domain.entity.JobOffer;
import com.upc.hrsystem.domain.repository.JobOfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class RejectOfferCommandHandler {
    private final JobOfferRepository repository;

    public void handle(RejectOfferCommand cmd) {
        JobOffer offer = repository.findById(cmd.getOfferId())
                .orElseThrow(() -> new IllegalArgumentException("Job offer not found with id: " + cmd.getOfferId()));

        offer.reject(cmd.getCandidateResponse());

        repository.save(offer);
    }
}
