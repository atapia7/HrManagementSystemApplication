package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.JobOffer;
import com.upc.hrsystem.domain.enums.OfferStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaJobOfferRepository extends JpaRepository<JobOffer, Long> {
    
    List<JobOffer> findByApplicationId(Long applicationId);
    
    List<JobOffer> findByStatus(OfferStatus status);
    
    @Query("SELECT jo FROM JobOffer jo WHERE jo.offeredByUser.id = :userId")
    List<JobOffer> findByOfferedByUserId(@Param("userId") Long userId);
    
    @Query("SELECT DISTINCT jo FROM JobOffer jo " +
            "LEFT JOIN FETCH jo.application " +
            "LEFT JOIN FETCH jo.offeredByUser " +
            "WHERE jo.application.id = :applicationId")
    List<JobOffer> findByApplicationIdWithRelations(@Param("applicationId") Long applicationId);
    
    @Query("SELECT DISTINCT jo FROM JobOffer jo " +
            "LEFT JOIN FETCH jo.application " +
            "LEFT JOIN FETCH jo.offeredByUser " +
            "WHERE jo.status = :status")
    List<JobOffer> findByStatusWithRelations(@Param("status") OfferStatus status);
}
