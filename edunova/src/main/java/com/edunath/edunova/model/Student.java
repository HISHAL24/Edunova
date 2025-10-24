// *** FIX: ENSURE THIS PACKAGE STATEMENT IS CORRECT ***
package com.edunath.edunova.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Model class for Student entity.
 * Represents a student profile in the career guidance system.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {


    private String username;
    // ... other fields ...

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }



    private String password;
    // other fields...

    // Add these methods
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String gradeLevel;
    private String interests;
    private BigDecimal academicScore;
    private String careerPathRecommendation;

    private String stream;

    public String getStream() {
    return stream;
}

public void setStream(String stream) {
    this.stream = stream;
}



    // Additional fields and logic as necessary
}
