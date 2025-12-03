package com.upc.hrsystem.application.job.offer;

import com.upc.hrsystem.application.job.offer.Command.CreateJobOfferCommand;
import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.JobOffer;
import com.upc.hrsystem.domain.repository.ApplicationRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.JobOfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateJobOfferCommandHandler {
    private final JobOfferRepository repository;
    private final ApplicationRepository applicationRepository;
    private final AppUserRepository userRepository;

    public Long handle(CreateJobOfferCommand cmd) {
        // Validar que la aplicación existe
        Application application = applicationRepository.findById(cmd.getApplicationId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + cmd.getApplicationId()));

        // Buscar el usuario que crea la oferta (opcional)
        AppUser createdBy = null;
        if (cmd.getCreatedById() != null) {
            createdBy = userRepository.findById(cmd.getCreatedById())
                    .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + cmd.getCreatedById()));
        }

        JobOffer offer = JobOffer.create(
                application,
                cmd.getOfferedSalary(),
                cmd.getSalaryCurrency(),
                cmd.getSalaryPeriod(),
                cmd.getVariableCompensation(),
                cmd.getBenefits(),
                cmd.getProposedStartDate(),
                cmd.getWorkLocation(),
                cmd.getAllowsRemoteWork() != null ? cmd.getAllowsRemoteWork() : false,
                cmd.getRemoteWorkPercentage(),
                cmd.getTermsAndConditions(),
                cmd.getContractDurationMonths(),
                cmd.getProbationPeriodDays(),
                cmd.getAnnualLeaveDays(),
                cmd.getExpiresAt(),
                cmd.getInternalNotes(),
                createdBy
        );

        repository.save(offer);

        return offer.getId();
    }
}
