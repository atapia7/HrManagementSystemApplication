package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.enums.NotificationType;
import com.upc.hrsystem.infrastructure.DTOs.Notification.NotificationFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaNotificationRepository extends JpaRepository<Notification, Long> {
    
    @Query("SELECT DISTINCT n FROM Notification n " +
            "LEFT JOIN FETCH n.user " +
            "WHERE n.user.id = :userId " +
            "ORDER BY n.sentDate DESC")
    List<Notification> findByUserId(@Param("userId") Long userId);
    
    @Query("SELECT DISTINCT n FROM Notification n " +
            "LEFT JOIN FETCH n.user " +
            "WHERE n.isRead = :isRead " +
            "ORDER BY n.sentDate DESC")
    List<Notification> findByIsRead(@Param("isRead") Boolean isRead);
    
    @Query("SELECT DISTINCT n FROM Notification n " +
            "LEFT JOIN FETCH n.user " +
            "WHERE n.notificationType = :notificationType " +
            "ORDER BY n.sentDate DESC")
    List<Notification> findByNotificationType(@Param("notificationType") NotificationType notificationType);
    
    @Query("SELECT DISTINCT n FROM Notification n " +
            "LEFT JOIN FETCH n.user " +
            "WHERE n.user.id = :userId AND n.isRead = false " +
            "ORDER BY n.sentDate DESC")
    List<Notification> findUnreadByUserId(@Param("userId") Long userId);

    @Query("SELECT DISTINCT n FROM Notification n " +
            "LEFT JOIN FETCH n.user " +
            "WHERE (:#{#filter.userId} IS NULL OR n.user.id = :#{#filter.userId}) AND " +
            "(:#{#filter.notificationType} IS NULL OR n.notificationType = :#{#filter.notificationType}) AND " +
            "(:#{#filter.isRead} IS NULL OR n.isRead = :#{#filter.isRead}) AND " +
            "(:#{#filter.isEmailSent} IS NULL OR n.isEmailSent = :#{#filter.isEmailSent}) AND " +
            "(:#{#filter.sentAfter} IS NULL OR n.sentDate >= :#{#filter.sentAfter}) AND " +
            "(:#{#filter.sentBefore} IS NULL OR n.sentDate <= :#{#filter.sentBefore}) AND " +
            "(:#{#filter.relatedEntityType} IS NULL OR n.relatedEntityType = :#{#filter.relatedEntityType}) " +
            "ORDER BY n.sentDate DESC")
    List<Notification> findAllFiltered(@Param("filter") NotificationFilter filter);

}
