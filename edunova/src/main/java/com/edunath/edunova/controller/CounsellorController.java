package com.edunath.edunova.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * Handles API requests for the Counsellor Module.
 * NOTE: Requires Spring Security roles to properly restrict access (e.g., ROLE_COUNSELLOR).
 * For this prototype, all methods are secured by default but roles are not yet implemented.
 */
@RestController
@RequestMapping("/api/counsellor")
public class CounsellorController {

    /**
     * Endpoint for the counsellor dashboard.
     * @return Mock data list of student queries.
     */
    @GetMapping("/dashboard")
    public ResponseEntity<?> getCounsellorDashboard() {
        // In a real app, this would fetch student queries, appointments, etc.
        return ResponseEntity.ok(List.of(
            "Student John Doe: Needs help choosing between Engineering and Law.",
            "Student Jane Smith: Requesting a 1:1 appointment for college essay review.",
            "New Student Query: What is the CLAT cut-off?"
        ));
    }

    /**
     * Endpoint to schedule a meeting with a student.
     */
    @PostMapping("/schedule/appointment")
    public ResponseEntity<String> scheduleAppointment() {
        // Logic to save appointment to database and notify student.
        return ResponseEntity.ok("Appointment scheduled successfully.");
    }

    /**
     * Endpoint to respond to a student query.
     */
    @PostMapping("/query/respond")
    public ResponseEntity<String> respondToQuery() {
        // Logic to update student query status and send a reply.
        return ResponseEntity.ok("Response sent to student.");
    }
}
