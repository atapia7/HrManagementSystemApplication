package com.upc.hrsystem.application.job.offer;

import com.upc.hrsystem.application.job.offer.Command.ApproveOfferCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.JobOffer;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.JobOfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ApproveOfferCommandHandler {
    private final JobOfferRepository repository;
    private final AppUserRepository userRepository;

    public void handle(ApproveOfferCommand cmd) {
        JobOffer offer = repository.findById(cmd.getOfferId())
                .orElseThrow(() -> new IllegalArgumentException("Job offer not found with id: " + cmd.getOfferId()));

        AppUser approver = userRepository.findById(cmd.getApprovedById())
                .orElseThrow(() -> new IllegalArgumentException("Approver not found with id: " + cmd.getApprovedById()));

        offer.approve(approver);

        repository.save(offer);
    }
}
