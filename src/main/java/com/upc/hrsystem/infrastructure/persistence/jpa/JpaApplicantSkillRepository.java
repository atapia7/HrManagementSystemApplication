package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaApplicantSkillRepository extends JpaRepository<ApplicantSkill, Long> {

    @Query("SELECT DISTINCT aps FROM ApplicantSkill aps " +
            "LEFT JOIN FETCH aps.applicant " +
            "LEFT JOIN FETCH aps.skill " +
            "WHERE aps.applicant.id = :applicantId")
    List<ApplicantSkill> findByApplicantIdWithRelations(@Param("applicantId") Long applicantId);

    @Query("SELECT aps FROM ApplicantSkill aps WHERE aps.applicant.id = :applicantId")
    List<ApplicantSkill> findByApplicantId(@Param("applicantId") Long applicantId);

    List<ApplicantSkill> findBySkillId(Long skillId);

    @Query("SELECT aps FROM ApplicantSkill aps " +
            "WHERE aps.applicant.id = :applicantId AND aps.proficiencyLevel = :level")
    List<ApplicantSkill> findByApplicantIdAndProficiencyLevel(
            @Param("applicantId") Long applicantId,
            @Param("level") ProficiencyLevel level);

    @Query("SELECT CASE WHEN COUNT(aps) > 0 THEN true ELSE false END FROM ApplicantSkill aps " +
            "WHERE aps.applicant.id = :applicantId AND aps.skill.id = :skillId")
    boolean existsByApplicantIdAndSkillId(
            @Param("applicantId") Long applicantId,
            @Param("skillId") Long skillId);
}
