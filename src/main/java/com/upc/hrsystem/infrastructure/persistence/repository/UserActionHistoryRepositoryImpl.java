package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.domain.repository.UserActionHistoryRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaUserActionHistoryRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserActionHistoryRepositoryImpl implements UserActionHistoryRepository {

    private final JpaUserActionHistoryRepository jpaRepository;

    public UserActionHistoryRepositoryImpl(JpaUserActionHistoryRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public UserActionHistory save(UserActionHistory history) {
        return jpaRepository.save(history);
    }

    @Override
    public List<UserActionHistory> findByUserId(Long userId) {
        return jpaRepository.findByUser_IdOrderByActionDateDesc(userId);
    }

    @Override
    public List<UserActionHistory> findAll() {
        return jpaRepository.findAll();
    }
}
