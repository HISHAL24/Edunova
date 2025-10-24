package com.edunath.edunova.service;

import com.edunath.edunova.model.College;
import com.edunath.edunova.model.Student;
import com.edunath.edunova.repository.CollegeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

public class CareerGuidanceServiceTest {

    @Mock
    private CollegeRepository collegeRepository;

    @InjectMocks
    private CareerGuidanceService careerGuidanceService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetCareerRecommendations_ScienceStream() {
        Student scienceStudent = new Student();
        scienceStudent.setStream("Science");

        List<String> recommendations = careerGuidanceService.getCareerRecommendations(scienceStudent);

        assertNotNull(recommendations);
        assertTrue(recommendations.get(0).contains("Engineering"));
        assertTrue(recommendations.get(1).contains("Medicine"));
        assertEquals(4, recommendations.size());
    }

    @Test
    void testGetCollegeRecommendations_SuccessfulMatch() {
        // Setup mock student with high score
        Student excellentStudent = new Student();
        excellentStudent.setStream("Arts");
        // store Double in academicScore (as per service usage)
        excellentStudent.setAcademicScore(new BigDecimal("97.00"));

        // Setup mock colleges
        College collegeA = new College();
        collegeA.setName("Top Arts College");
        collegeA.setMinCutOff(new BigDecimal("96.50"));
        collegeA.setStreamCompatibility("Arts");

        College collegeB = new College();
        collegeB.setName("Mid Arts College");
        collegeB.setMinCutOff(new BigDecimal("90.00"));
        collegeB.setStreamCompatibility("Arts");

        // Mock repository response to return list when 97.00 is used as Double
        when(collegeRepository.findByStreamCompatibilityAndMinCutOffLessThanEqual(
        "Arts",
        new BigDecimal("97.00")
        )).thenReturn(Arrays.asList(collegeA, collegeB));


        List<College> recommendedColleges = careerGuidanceService.getCollegeRecommendations(excellentStudent);

        assertNotNull(recommendedColleges);
        assertEquals(2, recommendedColleges.size());
        // Check sorting: Top Arts College (96.50) should be first
        assertEquals("Top Arts College", recommendedColleges.get(0).getName());
    }

    @Test
    void testGetCollegeRecommendations_ProfileIncomplete() {
        Student incompleteStudent = new Student();
        incompleteStudent.setStream("Science"); // Missing score

        List<College> recommendedColleges = careerGuidanceService.getCollegeRecommendations(incompleteStudent);

        // Should return empty list if score is missing (as per service logic)
        assertTrue(recommendedColleges.isEmpty());
    }
}

