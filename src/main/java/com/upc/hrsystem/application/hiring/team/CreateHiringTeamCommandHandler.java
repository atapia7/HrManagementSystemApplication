package com.upc.hrsystem.application.hiring.team;

import com.upc.hrsystem.application.hiring.team.Command.CreateHiringTeamCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.entity.HiringTeam;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.CompanyRepository;
import com.upc.hrsystem.domain.repository.HiringTeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateHiringTeamCommandHandler {
    private final HiringTeamRepository repository;
    private final CompanyRepository companyRepository;
    private final AppUserRepository userRepository;

    public Long handle(CreateHiringTeamCommand cmd) {
        // Validar que no exista un equipo con el mismo nombre
        if (repository.existsByName(cmd.getName())) {
            throw new IllegalArgumentException("Hiring team with name '" + cmd.getName() + "' already exists");
        }

        // Buscar la compañía
        Company company = companyRepository.findById(cmd.getCompanyId())
                .orElseThrow(() -> new IllegalArgumentException("Company not found with id: " + cmd.getCompanyId()));

        // Buscar el team lead si se proporciona
        AppUser teamLead = null;
        if (cmd.getTeamLeadId() != null) {
            teamLead = userRepository.findById(cmd.getTeamLeadId())
                    .orElseThrow(() -> new IllegalArgumentException("Team lead not found with id: " + cmd.getTeamLeadId()));
        }

        // Buscar el creador
        AppUser createdBy = null;
        if (cmd.getCreatedById() != null) {
            createdBy = userRepository.findById(cmd.getCreatedById())
                    .orElseThrow(() -> new IllegalArgumentException("Creator not found with id: " + cmd.getCreatedById()));
        }

        HiringTeam team = HiringTeam.create(
                cmd.getName(),
                cmd.getDescription(),
                company,
                teamLead,
                cmd.getMaxMembers(),
                cmd.getContactEmail(),
                createdBy
        );

        // Agregar miembros adicionales si se proporcionan
        if (cmd.getMemberIds() != null && !cmd.getMemberIds().isEmpty()) {
            for (Long memberId : cmd.getMemberIds()) {
                if (teamLead == null || !memberId.equals(cmd.getTeamLeadId())) {
                    AppUser member = userRepository.findById(memberId)
                            .orElseThrow(() -> new IllegalArgumentException("Member not found with id: " + memberId));
                    team.addMember(member);
                }
            }
        }

        repository.save(team);

        return team.getId();
    }
}
