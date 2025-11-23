package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.enums.NotificationType;
import com.upc.hrsystem.domain.repository.NotificationRepository;
import com.upc.hrsystem.infrastructure.DTOs.Notification.NotificationFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaNotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class NotificationRepositoryImpl implements NotificationRepository {

    private final JpaNotificationRepository jpaRepository;

    @Override
    public Notification save(Notification notification) {
        return jpaRepository.save(notification);
    }

    @Override
    public Optional<Notification> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Notification> findAll(NotificationFilter filter) {
        return jpaRepository.findAllFiltered(filter);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public List<Notification> findByUserId(Long userId) {
        return jpaRepository.findByUserId(userId);
    }

    @Override
    public List<Notification> findByIsRead(Boolean isRead) {
        return jpaRepository.findByIsRead(isRead);
    }

    @Override
    public List<Notification> findByNotificationType(NotificationType notificationType) {
        return jpaRepository.findByNotificationType(notificationType);
    }

    @Override
    public List<Notification> findUnreadByUserId(Long userId) {
        return jpaRepository.findUnreadByUserId(userId);
    }
}
