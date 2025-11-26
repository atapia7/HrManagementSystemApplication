package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.UserActionHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaUserActionHistoryRepository extends JpaRepository<UserActionHistory, Long> {
    List<UserActionHistory> findByUserId(Long userId);
    List<UserActionHistory> findByActionType(com.upc.hrsystem.domain.enums.UserActionType actionType);
    List<UserActionHistory> findByEntityType(String entityType);
}

