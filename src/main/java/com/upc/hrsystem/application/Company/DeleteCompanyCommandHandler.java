package com.upc.hrsystem.application.Company;

import com.upc.hrsystem.application.Company.Command.DeleteCompanyCommand;
import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteCompanyCommandHandler {
    private final CompanyRepository repository;

    public void handle(DeleteCompanyCommand cmd) {
        Company company = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("Company not found"));

        if (company.hasAdvertisements()) {
            throw new IllegalStateException("Cannot delete company with associated advertisements");
        }

        repository.deleteById(cmd.getId());
    }
}

