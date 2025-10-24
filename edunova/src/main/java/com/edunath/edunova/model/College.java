package com.edunath.edunova.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.math.BigDecimal;

/**
 * Represents a college or institution offering specific courses.
 * Mapped to the 'colleges' table.
 */
@Entity
@Table(name = "colleges")
@Data
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private String courseOffered;
    private String streamCompatibility; // e.g., Science, Commerce, Arts
    private BigDecimal minCutOff; // Minimum academic score needed for entry
    private String entranceExamRequired; // e.g., JEE Main, NEET, CLAT
    

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getStreamCompatibility() { return streamCompatibility; }
    public void setStreamCompatibility(String streamCompatibility) { this.streamCompatibility = streamCompatibility; }
    public BigDecimal getMinCutOff() { return minCutOff; }
    public void setMinCutOff(BigDecimal minCutOff) { this.minCutOff = minCutOff; }

}
