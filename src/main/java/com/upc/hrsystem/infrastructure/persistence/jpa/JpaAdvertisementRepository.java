package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Advertisement;
import com.upc.hrsystem.domain.enums.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaAdvertisementRepository extends JpaRepository<Advertisement, Long> {

    @Query("SELECT DISTINCT a FROM Advertisement a " +
            "LEFT JOIN FETCH a.category " +
            "LEFT JOIN FETCH a.location " +
            "LEFT JOIN FETCH a.recruiter " +
            "LEFT JOIN FETCH a.company")
    List<Advertisement> findAllWithRelations();

    @Query("SELECT DISTINCT a FROM Advertisement a " +
            "LEFT JOIN FETCH a.category " +
            "LEFT JOIN FETCH a.location " +
            "LEFT JOIN FETCH a.recruiter " +
            "LEFT JOIN FETCH a.company " +
            "WHERE a.Id = :id")
    Optional<Advertisement> findByIdWithRelations(@Param("id") Long id);

    @Query("SELECT DISTINCT a FROM Advertisement a " +
            "LEFT JOIN FETCH a.category " +
            "LEFT JOIN FETCH a.location " +
            "LEFT JOIN FETCH a.recruiter " +
            "LEFT JOIN FETCH a.company " +
            "WHERE a.status = :status")
    List<Advertisement> findByStatusWithRelations(@Param("status") Boolean status);

    @Query("SELECT DISTINCT a FROM Advertisement a " +
            "LEFT JOIN FETCH a.category " +
            "LEFT JOIN FETCH a.location " +
            "LEFT JOIN FETCH a.recruiter " +
            "LEFT JOIN FETCH a.company " +
            "WHERE a.recruiter.id = :recruiterId")
    List<Advertisement> findByRecruiterIdWithRelations(@Param("recruiterId") Long recruiterId);

    @Query("SELECT DISTINCT a FROM Advertisement a " +
            "LEFT JOIN FETCH a.category " +
            "LEFT JOIN FETCH a.location " +
            "LEFT JOIN FETCH a.recruiter " +
            "LEFT JOIN FETCH a.company " +
            "WHERE a.category.Id = :categoryId")
    List<Advertisement> findByCategoryIdWithRelations(@Param("categoryId") Long categoryId);

    @Query("SELECT DISTINCT a FROM Advertisement a " +
            "LEFT JOIN FETCH a.category " +
            "LEFT JOIN FETCH a.location " +
            "LEFT JOIN FETCH a.recruiter " +
            "LEFT JOIN FETCH a.company " +
            "WHERE a.location.id = :locationId")
    List<Advertisement> findByLocationIdWithRelations(@Param("locationId") Long locationId);

    @Query("SELECT DISTINCT a FROM Advertisement a " +
            "LEFT JOIN FETCH a.category " +
            "LEFT JOIN FETCH a.location " +
            "LEFT JOIN FETCH a.recruiter " +
            "LEFT JOIN FETCH a.company " +
            "WHERE a.jobType = :jobType")
    List<Advertisement> findByJobTypeWithRelations(@Param("jobType") JobType jobType);
}

