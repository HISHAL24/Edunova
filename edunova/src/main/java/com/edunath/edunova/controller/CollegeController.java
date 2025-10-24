package com.edunath.edunova.controller;

import com.edunath.edunova.model.College;
import com.edunath.edunova.model.Student;
import com.edunath.edunova.repository.StudentRepository;
import com.edunath.edunova.service.CareerGuidanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.Collections; // <-- Import now used correctly
import java.util.List;
import java.util.Optional;

/**
 * Handles API requests related to College searching and recommendations.
 */
@RestController
@RequestMapping("/api/colleges")
public class CollegeController {

    private final StudentRepository studentRepository;
    private final CareerGuidanceService careerGuidanceService;

    public CollegeController(StudentRepository studentRepository, CareerGuidanceService careerGuidanceService) {
        this.studentRepository = studentRepository;
        this.careerGuidanceService = careerGuidanceService;
    }

    /**
     * Endpoint to get personalized college recommendations based on student profile. (Secured)
     * The logic resides in CareerGuidanceService.
     * * @param principal The authenticated user principal.
     * @return A list of recommended colleges or a 404/empty list response.
     */
    @GetMapping("/recommendations")
    // Explicitly define the return type for type safety
    public ResponseEntity<List<College>> getCollegeRecommendations(Principal principal) {
        // 1. Check if the authenticated user (principal) has a corresponding Student profile
        Optional<Student> studentOpt = studentRepository.findByUsername(principal.getName());

        if (studentOpt.isEmpty()) {
            // If student profile not found, return 404 Not Found.
            // Using build() without a body is appropriate here.
            return ResponseEntity.notFound().build(); 
        }

        Student student = studentOpt.get();
        List<College> recommendations = careerGuidanceService.getCollegeRecommendations(student);

        if (recommendations.isEmpty()) {
            // Return 200 OK with an explicitly empty list if no matches were found.
            // This resolves the "List cannot be converted to String" type conflict we avoided earlier.
            return ResponseEntity.ok(Collections.emptyList()); 
        }

        return ResponseEntity.ok(recommendations);
    }
}
