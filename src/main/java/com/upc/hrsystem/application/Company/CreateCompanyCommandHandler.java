package com.upc.hrsystem.application.Company;

import com.upc.hrsystem.application.Company.Command.CreateCompanyCommand;
import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateCompanyCommandHandler {
    private final CompanyRepository repository;

    public Long handle(CreateCompanyCommand cmd) {
        // Validar que no exista una compañía con el mismo nombre
        if (repository.existsByName(cmd.getName())) {
            throw new IllegalArgumentException("Company with name '" + cmd.getName() + "' already exists");
        }

        Company company = Company.create(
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

        repository.save(company);

        return company.getId();
    }
}
