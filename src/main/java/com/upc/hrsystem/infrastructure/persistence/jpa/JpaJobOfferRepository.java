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

    @Query("SELECT DISTINCT jo FROM JobOffer jo " +
            "LEFT JOIN FETCH jo.application " +
            "WHERE jo.application.id = :applicationId")
    List<JobOffer> findByApplicationIdWithRelations(@Param("applicationId") Long applicationId);

    @Query("SELECT jo FROM JobOffer jo WHERE jo.application.id = :applicationId")
    List<JobOffer> findByApplicationId(@Param("applicationId") Long applicationId);

    List<JobOffer> findByStatus(OfferStatus status);

    @Query("SELECT jo FROM JobOffer jo WHERE jo.application.id = :userId")
    List<JobOffer> findByOfferedByUserId(@Param("userId") Long userId);
    
    @Query("SELECT jo FROM JobOffer jo WHERE jo.status = :status ORDER BY jo.createdAt DESC")
    List<JobOffer> findByStatusOrderByCreatedDateDesc(@Param("status") OfferStatus status);
}
