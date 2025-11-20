package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.InstitutionalInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaInstitutionalInfoRepository
        extends JpaRepository<InstitutionalInfo, Long> {

    Optional<InstitutionalInfo> findTopByOrderByUpdatedAtDesc();
}
