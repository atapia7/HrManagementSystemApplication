package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.InstitutionalInfo;
import com.upc.hrsystem.domain.repository.InstitutionalInfoRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaInstitutionalInfoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class InstitutionalInfoRepositoryImpl implements InstitutionalInfoRepository {

    private final JpaInstitutionalInfoRepository jpaRepository;

    public InstitutionalInfoRepositoryImpl(JpaInstitutionalInfoRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<InstitutionalInfo> findCurrent() {
        return Optional.ofNullable(jpaRepository.findTopByOrderByIdAsc());
    }

    @Override
    public InstitutionalInfo save(InstitutionalInfo info) {
        return jpaRepository.save(info);
    }
}
