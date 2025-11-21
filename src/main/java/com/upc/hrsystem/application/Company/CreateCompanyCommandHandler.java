package com.upc.hrsystem.application.Company;

import com.upc.hrsystem.application.Company.Command.CreateCompanyCommand;
import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.repository.CompanyRepository;
import com.upc.hrsystem.domain.service.CompanyDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateCompanyCommandHandler {
    private final CompanyRepository repository;
    private final CompanyDomainService domainService;

    public Long handle(CreateCompanyCommand cmd) {
        domainService.validateCompanyUniqueness(cmd.getName());
        domainService.validateDescription(cmd.getDescription());
        domainService.validateWebsite(cmd.getWebsite());
        domainService.validatePhoneNumber(cmd.getPhoneNumber());
        domainService.validateEmail(cmd.getEmail());
        domainService.validateAddress(cmd.getAddress());
        domainService.validateIndustry(cmd.getIndustry());
        domainService.validateNumberOfEmployees(cmd.getNumberOfEmployees());
        domainService.validateLogoPath(cmd.getLogoPath());

        Company company = Company.create(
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

        return company.getId();
    }
}

