package com.edunath.edunova.service;

import com.edunath.edunova.model.Student;
import com.edunath.edunova.repository.StudentRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

/**
 * Custom UserDetailsService implementation for Spring Security.
 * This service loads student details by username during the login process.
 */
@Service
public class StudentService implements UserDetailsService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Loads the user (Student) data required by Spring Security for authentication.
     * @param username The username provided during login.
     * @return UserDetails object containing user's credentials and authorities.
     * @throws UsernameNotFoundException if the student is not found.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Student not found with username: " + username));

        // Note: For a college project prototype, we are using a simplified UserDetails object.
        // In a real application, you would need to define roles/authorities (e.g., ROLE_STUDENT)
        return new org.springframework.security.core.userdetails.User(
                student.getUsername(),
                student.getPassword(), // Hashed password
                new ArrayList<>() // Empty list for authorities (roles)
        );
    }

    /**
     * Finds a student by username. Useful for controllers.
     * @param username The username to search for.
     * @return The Student object.
     */
    public Student getStudentByUsername(String username) {
        return studentRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Student not found."));
    }
}

