package com.edunath.edunova.controller;

import com.edunath.edunova.model.Student;
import com.edunath.edunova.repository.StudentRepository;
import com.edunath.edunova.service.CareerGuidanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Handles API requests related to Student profile and core guidance features.
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;
    private final CareerGuidanceService careerGuidanceService;

    public StudentController(StudentRepository studentRepository, PasswordEncoder passwordEncoder, CareerGuidanceService careerGuidanceService) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
        this.careerGuidanceService = careerGuidanceService;
    }

    /**
     * Endpoint to register a new student (Public access).
     * Has validation for existing username/email.
     */
    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody Student student) {
        // Basic validation
        if (studentRepository.findByUsername(student.getName()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Username already exists."));
        }
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email already registered."));
        }

        // Hash the password before saving for security
        student.setPassword(passwordEncoder.encode(student.getPassword()));
        Student savedStudent = studentRepository.save(student);
        // Clear password before sending back
        savedStudent.setPassword(null);
        return ResponseEntity.ok(savedStudent);
    }

    /**
     * Endpoint to get the profile of the currently authenticated student. (Secured)
     */
    @GetMapping("/profile")
    public ResponseEntity<Student> getStudentProfile(Principal principal) {
        Optional<Student> studentOpt = studentRepository.findByUsername(principal.getName());

        if (studentOpt.isEmpty()) {
            return ResponseEntity.status(404).build(); // Should ideally not happen if authenticated
        }

        Student student = studentOpt.get();
        // Clear sensitive data before sending
        student.setPassword(null);
        return ResponseEntity.ok(student);
    }

    /**
     * Endpoint to get personalized career recommendations based on stream. (Secured)
     */
    @GetMapping("/recommendations")
    public ResponseEntity<List<String>> getRecommendations(Principal principal) {
        Optional<Student> studentOpt = studentRepository.findByUsername(principal.getName());

        if (studentOpt.isEmpty()) {
            return ResponseEntity.status(401).build();
        }

        List<String> recommendations = careerGuidanceService.getCareerRecommendations(studentOpt.get());
        return ResponseEntity.ok(recommendations);
    }
}