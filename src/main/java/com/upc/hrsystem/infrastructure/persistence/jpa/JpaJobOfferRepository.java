package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.JobOffer;
import com.upc.hrsystem.domain.enums.OfferStatus;
import com.upc.hrsystem.infrastructure.DTOs.JobOffer.JobOfferFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaJobOfferRepository extends JpaRepository<JobOffer, Long> {

    @Query("SELECT DISTINCT jo FROM JobOffer jo " +
            "LEFT JOIN FETCH jo.application " +
            "LEFT JOIN FETCH jo.createdBy " +
            "LEFT JOIN FETCH jo.approvedBy " +
            "WHERE jo.application.id = :applicationId")
    List<JobOffer> findByApplicationIdWithRelations(@Param("applicationId") Long applicationId);

    @Query("SELECT jo FROM JobOffer jo WHERE jo.application.id = :applicationId")
    List<JobOffer> findByApplicationId(@Param("applicationId") Long applicationId);

    List<JobOffer> findByStatus(OfferStatus status);

    @Query("SELECT jo FROM JobOffer jo WHERE jo.createdBy.id = :userId")
    List<JobOffer> findByOfferedByUserId(@Param("userId") Long userId);
    
    @Query("SELECT jo FROM JobOffer jo WHERE jo.status = :status ORDER BY jo.createdAt DESC")
    List<JobOffer> findByStatusOrderByCreatedDateDesc(@Param("status") OfferStatus status);

    @Query("SELECT DISTINCT jo FROM JobOffer jo " +
            "LEFT JOIN FETCH jo.application " +
            "LEFT JOIN FETCH jo.createdBy " +
            "LEFT JOIN FETCH jo.approvedBy " +
            "WHERE (:#{#filter.applicationId} IS NULL OR jo.application.id = :#{#filter.applicationId}) AND " +
            "(:#{#filter.status} IS NULL OR jo.status = :#{#filter.status}) AND " +
            "(:#{#filter.createdById} IS NULL OR jo.createdBy.id = :#{#filter.createdById}) AND " +
            "(:#{#filter.approvedById} IS NULL OR jo.approvedBy.id = :#{#filter.approvedById}) AND " +
            "(:#{#filter.allowsRemoteWork} IS NULL OR jo.allowsRemoteWork = :#{#filter.allowsRemoteWork})")
    List<JobOffer> findAll(@Param("filter") JobOfferFilter filter);
}
