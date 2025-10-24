package com.edunath.edunova.repository;

import com.edunath.edunova.model.College;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository interface for College entities.
 * Spring Data JPA automatically provides CRUD operations.
 */
@Repository
public interface CollegeRepository extends JpaRepository<College, Long> {

    /**
     * Finds colleges where the streamCompatibility matches the given stream
     * AND the minimum required cut-off is less than or equal to the student's score.
     * * The method name follows Spring Data JPA's query creation convention.
     * @param stream The stream (e.g., "Science", "Arts") to match compatibility.
     * @param minCutOff The student's academic score, used as the maximum cut-off to consider.
     * @return A list of matching College entities.
     */
    List<College> findByStreamCompatibilityAndMinCutOffLessThanEqual(String stream, BigDecimal minCutOff);


}

