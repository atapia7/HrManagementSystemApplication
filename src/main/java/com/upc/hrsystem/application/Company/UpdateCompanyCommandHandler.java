package com.upc.hrsystem.application.Company;

import com.upc.hrsystem.application.Company.Command.UpdateCompanyCommand;
import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateCompanyCommandHandler {
    private final CompanyRepository repository;

    public void handle(UpdateCompanyCommand cmd) {
        Company company = repository.findById(cmd.getCompanyId())
                .orElseThrow(() -> new IllegalArgumentException("Company not found with id: " + cmd.getCompanyId()));

        if (cmd.getName() != null) {
            boolean exist = repository.existsByName(cmd.getName());
            if (exist) {
                throw new IllegalArgumentException("Company with name '" + cmd.getName() + "' already exists");
            }
        }

        company.update(
                cmd.getName(),
                cmd.getDescription(),
                cmd.getWebsite(),
                cmd.getPhoneNumber(),
                cmd.getEmail(),
                cmd.getAddress(),
                cmd.getIndustryType(),
                cmd.getNumberOfEmployees(),
                cmd.getFoundedYear(),
                cmd.getLogoPath()
        );

        if (cmd.getIsActive() != null) {
            if (cmd.getIsActive()) {
                company.activate();
            } else {
                company.deactivate();
            }
        }
        
        repository.save(company);
    }
}
