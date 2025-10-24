package com.edunath.edunova.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Represents a specific career path (e.g., Software Engineer, CA, Lawyer).
 * Used for detailed guidance and linking to required education.
 */
@Entity
@Table(name = "careers")
@Data
public class Career {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String requiredStream; // e.g., Science, Commerce, Arts
    private String educationPath; // e.g., B.Tech -> M.Tech
    private String aptitudeRequired; // e.g., Logical Reasoning, Mathematical Ability
    private String description;
}

