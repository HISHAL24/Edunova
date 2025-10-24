package com.edunath.edunova.controller;

import com.edunath.edunova.model.Notification;
import com.edunath.edunova.repository.NotificationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Handles API requests for public notifications (entrance exams, deadlines).
 * This endpoint is publicly accessible without login.
 */
@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationRepository notificationRepository;

    public NotificationController(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    /**
     * Retrieves a list of all active upcoming entrance exams and deadlines.
     */
    @GetMapping
    public ResponseEntity<List<Notification>> getAllActiveNotifications() {
        // Fetches notifications marked as active, ordered by the exam date
        List<Notification> notifications = notificationRepository.findAllByIsActiveOrderByExamDateAsc(true);
        return ResponseEntity.ok(notifications);
    }
}