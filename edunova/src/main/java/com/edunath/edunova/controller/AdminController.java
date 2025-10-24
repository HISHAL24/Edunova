package com.edunath.edunova.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Handles API requests for the Admin Module.
 * NOTE: Requires strict Spring Security roles (e.g., ROLE_ADMIN) to restrict access.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    /**
     * Provides a summary of system statistics.
     */
    @GetMapping("/analytics")
    public ResponseEntity<?> getSystemAnalytics() {
        // Logic to fetch counts from repositories
        return ResponseEntity.ok(List.of(
            new AnalyticsData("Total Students", 1500),
            new AnalyticsData("Total Counsellors", 15),
            new AnalyticsData("Colleges in Database", 350),
            new AnalyticsData("Active Queries", 45)
        ));
    }

    /**
     * Endpoint to manage (add/update/delete) notification data.
     */
    @PostMapping("/notifications/manage")
    public ResponseEntity<String> manageNotifications() {
        // Logic to handle adding/updating/deleting notifications/exams.
        return ResponseEntity.ok("Notifications updated successfully.");
    }

    /**
     * Endpoint to ban or suspend a user (student or counsellor).
     */
    @PostMapping("/user/suspend")
    public ResponseEntity<String> suspendUser() {
        // Logic to update user status in the database.
        return ResponseEntity.ok("User suspended.");
    }
    @SuppressWarnings("unused")
    // Inner class for mock analytics data
    private static class AnalyticsData {
        public String metric;
        public int count;

        public AnalyticsData(String metric, int count) {
            this.metric = metric;
            this.count = count;
        }
    }
}
