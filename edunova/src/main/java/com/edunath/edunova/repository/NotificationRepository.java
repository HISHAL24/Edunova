package com.edunath.edunova.repository;

import com.edunath.edunova.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Notification entities.
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    /** Finds all active notifications, ordered by exam date ascending. */
    List<Notification> findAllByIsActiveOrderByExamDateAsc(boolean isActive);
}
