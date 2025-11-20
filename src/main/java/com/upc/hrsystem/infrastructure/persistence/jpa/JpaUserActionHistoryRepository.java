package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.UserActionHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaUserActionHistoryRepository
        extends JpaRepository<UserActionHistory, Long> {

    // asumiendo que la entidad tiene un campo "AppUser user"
    List<UserActionHistory> findByUser_IdOrderByActionDateDesc(Long userId);
}
