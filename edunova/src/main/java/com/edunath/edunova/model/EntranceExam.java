package com.edunath.edunova.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDate;

/**
 * Represents a competitive entrance examination.
 * This entity is similar to the Notification entity but is focused purely on exam structure
 * rather than simple announcements.
 */
@Entity
@Table(name = "entrance_exams")
@Data
public class EntranceExam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String requiredStreams; // Comma-separated list: "Science, Commerce"
    private String primaryCourse; // e.g., Engineering, Medicine, Law
    private LocalDate registrationDeadline;
    private LocalDate examDate;
    private String officialWebsite;
    private String eligibilityCriteria;
}

