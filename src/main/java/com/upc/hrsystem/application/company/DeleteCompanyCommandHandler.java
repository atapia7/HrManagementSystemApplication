package com.upc.hrsystem.application.company;

import com.upc.hrsystem.application.company.Command.DeleteCompanyCommand;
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
        if (!repository.findById(cmd.getCompanyId()).isPresent()) {
            throw new IllegalArgumentException("Company not found with id: " + cmd.getCompanyId());
        }

        repository.deleteById(cmd.getCompanyId());
    }
}
