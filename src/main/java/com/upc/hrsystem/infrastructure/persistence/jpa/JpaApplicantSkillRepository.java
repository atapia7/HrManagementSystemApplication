package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import com.upc.hrsystem.infrastructure.DTOs.ApplicantSkill.ApplicantSkillFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaApplicantSkillRepository extends JpaRepository<ApplicantSkill, Long> {
    
    @Query("SELECT DISTINCT aps FROM ApplicantSkill aps " +
            "LEFT JOIN FETCH aps.applicant " +
            "LEFT JOIN FETCH aps.skill s " +
            "LEFT JOIN FETCH s.relatedJobCategory " +
            "WHERE aps.applicant.id = :applicantId " +
            "ORDER BY aps.isFeatured DESC, aps.yearsOfExperience DESC")
    List<ApplicantSkill> findByApplicantId(@Param("applicantId") Long applicantId);
    
    @Query("SELECT DISTINCT aps FROM ApplicantSkill aps " +
            "LEFT JOIN FETCH aps.applicant " +
            "LEFT JOIN FETCH aps.skill s " +
            "LEFT JOIN FETCH s.relatedJobCategory " +
            "WHERE aps.skill.id = :skillId " +
            "ORDER BY aps.proficiencyLevel DESC, aps.yearsOfExperience DESC")
    List<ApplicantSkill> findBySkillId(@Param("skillId") Long skillId);
    
    @Query("SELECT DISTINCT aps FROM ApplicantSkill aps " +
            "LEFT JOIN FETCH aps.applicant " +
            "LEFT JOIN FETCH aps.skill s " +
            "LEFT JOIN FETCH s.relatedJobCategory " +
            "WHERE aps.proficiencyLevel = :proficiencyLevel " +
            "ORDER BY aps.yearsOfExperience DESC")
    List<ApplicantSkill> findByProficiencyLevel(@Param("proficiencyLevel") ProficiencyLevel proficiencyLevel);
    
    @Query("SELECT DISTINCT aps FROM ApplicantSkill aps " +
            "LEFT JOIN FETCH aps.applicant " +
            "LEFT JOIN FETCH aps.skill s " +
            "LEFT JOIN FETCH s.relatedJobCategory " +
            "WHERE aps.isVerified = :isVerified " +
            "ORDER BY aps.verifiedAt DESC NULLS LAST")
    List<ApplicantSkill> findByIsVerified(@Param("isVerified") Boolean isVerified);
    
    @Query("SELECT DISTINCT aps FROM ApplicantSkill aps " +
            "LEFT JOIN FETCH aps.applicant " +
            "LEFT JOIN FETCH aps.skill s " +
            "LEFT JOIN FETCH s.relatedJobCategory " +
            "WHERE aps.isFeatured = :isFeatured " +
            "ORDER BY aps.yearsOfExperience DESC")
    List<ApplicantSkill> findByIsFeatured(@Param("isFeatured") Boolean isFeatured);
    
    @Query("SELECT DISTINCT aps FROM ApplicantSkill aps " +
            "LEFT JOIN FETCH aps.applicant " +
            "LEFT JOIN FETCH aps.skill s " +
            "LEFT JOIN FETCH s.relatedJobCategory " +
            "WHERE aps.applicant.id = :applicantId " +
            "AND aps.proficiencyLevel = :level " +
            "ORDER BY aps.yearsOfExperience DESC")
    List<ApplicantSkill> findByApplicantIdAndProficiencyLevel(
            @Param("applicantId") Long applicantId, 
            @Param("level") ProficiencyLevel level);
    
    @Query("SELECT DISTINCT aps FROM ApplicantSkill aps " +
            "LEFT JOIN FETCH aps.applicant " +
            "LEFT JOIN FETCH aps.skill s " +
            "LEFT JOIN FETCH s.relatedJobCategory " +
            "WHERE s.isActive = true " +
            "ORDER BY aps.isFeatured DESC, aps.proficiencyLevel DESC")
    List<ApplicantSkill> findAllActiveSkills();
    
    boolean existsByApplicantIdAndSkillId(Long applicantId, Long skillId);

    @Query("SELECT DISTINCT aps FROM ApplicantSkill aps " +
            "LEFT JOIN FETCH aps.applicant a " +
            "LEFT JOIN FETCH aps.skill s " +
            "LEFT JOIN FETCH s.relatedJobCategory " +
            "WHERE (:#{#filter.applicantId} IS NULL OR aps.applicant.id = :#{#filter.applicantId}) AND " +
            "(:#{#filter.skillId} IS NULL OR aps.skill.id = :#{#filter.skillId}) AND " +
            "(:#{#filter.proficiencyLevel} IS NULL OR aps.proficiencyLevel = :#{#filter.proficiencyLevel}) AND " +
            "(:#{#filter.isVerified} IS NULL OR aps.isVerified = :#{#filter.isVerified}) AND " +
            "(:#{#filter.isFeatured} IS NULL OR aps.isFeatured = :#{#filter.isFeatured}) AND " +
            "(:#{#filter.minYearsOfExperience} IS NULL OR aps.yearsOfExperience >= :#{#filter.minYearsOfExperience}) " +
            "ORDER BY aps.isFeatured DESC, aps.proficiencyLevel DESC, aps.yearsOfExperience DESC")
    List<ApplicantSkill> findAllFiltered(@Param("filter") ApplicantSkillFilter filter);
}
