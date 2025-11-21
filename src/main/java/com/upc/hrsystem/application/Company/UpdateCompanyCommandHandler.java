package com.upc.hrsystem.application.Company;

import com.upc.hrsystem.application.Company.Command.UpdateCompanyCommand;
import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.repository.CompanyRepository;
import com.upc.hrsystem.domain.service.CompanyDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateCompanyCommandHandler {
    private final CompanyRepository repository;
    private final CompanyDomainService domainService;

    public void handle(UpdateCompanyCommand cmd) {
        Company company = repository.findById(cmd.getCompanyId())
                .orElseThrow(() -> new IllegalArgumentException("Company not found"));

        if (cmd.getName() != null && !cmd.getName().equals(company.getName())) {
            domainService.validateCompanyUniqueness(cmd.getName());
        }
        domainService.validateDescription(cmd.getDescription());
        domainService.validateWebsite(cmd.getWebsite());
        domainService.validatePhoneNumber(cmd.getPhoneNumber());
        domainService.validateEmail(cmd.getEmail());
        domainService.validateAddress(cmd.getAddress());
        domainService.validateIndustry(cmd.getIndustry());
        domainService.validateNumberOfEmployees(cmd.getNumberOfEmployees());
        domainService.validateLogoPath(cmd.getLogoPath());

        company.update(
                cmd.getName(),
                cmd.getDescription(),
                cmd.getWebsite(),
                cmd.getPhoneNumber(),
                cmd.getEmail(),
                cmd.getAddress(),
                cmd.getIndustry(),
                cmd.getNumberOfEmployees(),
                cmd.getStatus(),
                cmd.getLogoPath()
        );

        repository.save(company);
    }
}

