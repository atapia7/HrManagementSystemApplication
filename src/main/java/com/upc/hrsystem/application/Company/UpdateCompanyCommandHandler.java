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

        String nameToUpdate = company.getName();

        if (cmd.getName() != null) {
            if (!cmd.getName().equals(company.getName())) {
                boolean exist = repository.existsByName(cmd.getName());
                if (exist) {
                    throw new IllegalArgumentException("Company with name '" + cmd.getName() + "' already exists");
                }
            }
            nameToUpdate = cmd.getName();
        }

        company.update(
                nameToUpdate,
                cmd.getDescription() != null ? cmd.getDescription() : company.getDescription(),
                cmd.getWebsite() != null ? cmd.getWebsite() : company.getWebsite(),
                cmd.getPhoneNumber() != null ? cmd.getPhoneNumber() : company.getPhoneNumber(),
                cmd.getEmail() != null ? cmd.getEmail() : company.getEmail(),
                cmd.getAddress() != null ? cmd.getAddress() : company.getAddress(),
                cmd.getIndustryType() != null ? cmd.getIndustryType() : company.getIndustryType(),
                cmd.getNumberOfEmployees() != null ? cmd.getNumberOfEmployees() : company.getNumberOfEmployees(),
                cmd.getFoundedYear() != null ? cmd.getFoundedYear() : company.getFoundedYear(),
                cmd.getLogoPath() != null ? cmd.getLogoPath() : company.getLogoPath()
        );

        if (cmd.getActive() != null) {
            if (cmd.getActive()) {
                company.activate();
            } else {
                company.deactivate();
            }
        }
            
        repository.save(company);
    }
}
