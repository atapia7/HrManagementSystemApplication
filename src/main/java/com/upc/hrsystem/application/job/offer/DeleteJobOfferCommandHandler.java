package com.upc.hrsystem.application.job.offer;

import com.upc.hrsystem.application.job.offer.Command.DeleteJobOfferCommand;
import com.upc.hrsystem.domain.repository.JobOfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteJobOfferCommandHandler {
    private final JobOfferRepository repository;

    public void handle(DeleteJobOfferCommand cmd) {
        if (!repository.findById(cmd.getOfferId()).isPresent()) {
            throw new IllegalArgumentException("Job offer not found with id: " + cmd.getOfferId());
        }

        repository.deleteById(cmd.getOfferId());
    }
}
