package com.edunath.edunova.repository;

import com.edunath.edunova.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Student entities.
 * Provides basic CRUD operations and custom finders.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /** Finds a Student by their username for authentication. */
    Optional<Student> findByUsername(String username);

    /** Finds a Student by their email. */
    Optional<Student> findByEmail(String email);
}
