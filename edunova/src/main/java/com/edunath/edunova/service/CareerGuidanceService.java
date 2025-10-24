package com.edunath.edunova.service;

import com.edunath.edunova.model.College;
import com.edunath.edunova.model.Student;
import com.edunath.edunova.repository.CollegeRepository;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Core business logic for career and college recommendations.
 * This class handles the logic for matching students to colleges based on their profile
 * and providing general career path guidance based on their stream.
 */
@Service
public class CareerGuidanceService {

    @Autowired
    private CollegeRepository collegeRepository;

    /**
     * Generates a list of college recommendations based on the student's profile (score and stream).
     * @param student The student entity containing profile data (stream, score).
     * @return A list of recommended colleges.
     */
    public List<College> getCollegeRecommendations(Student student) {
        // Validation check (required for unit tests to pass if data is missing)
        if (student.getStream() == null || student.getAcademicScore() == null) {
            return Collections.emptyList();
        }

        String stream = student.getStream();
        BigDecimal studentScore = student.getAcademicScore();

        
        // Fetch colleges where the stream matches and the required cut-off is within the student's score
        List<College> recommendedColleges = collegeRepository.findByStreamCompatibilityAndMinCutOffLessThanEqual(
            stream, 
            studentScore
        );
        
        // Sort the results in-memory by MinCutOff in descending order 
        // (highest cut-off/top colleges first).
        recommendedColleges.sort((c1, c2) -> c2.getMinCutOff().compareTo(c1.getMinCutOff()));
        
        return recommendedColleges;
    }
    
    /**
     * Provides mock career recommendations based on the student's profile stream.
     * @param student The student profile data.
     * @return A list of recommended careers.
     */
    public List<String> getCareerRecommendations(Student student) {
        if (student == null || student.getStream() == null) {
            return List.of("Please complete your profile for personalized recommendations.");
        }

        String stream = student.getStream().toLowerCase();

        if ("science".equals(stream)) {
            return List.of(
                "Engineering (B.Tech/B.E.) - Focus on competitive exams (JEE, BITSAT).",
                "Medicine (M.B.B.S./B.D.S.) - Prepare for NEET.",
                "Pure Sciences (B.Sc.) - Pathway to research and academia.",
                "Data Science / Computer Applications (BCA/B.Sc. CS) - High growth area."
            );
        } else if ("commerce".equals(stream)) {
            return List.of(
                "Chartered Accountancy (CA) - Highly respected professional degree.",
                "Business Administration (BBA) - Excellent foundation for MBA.",
                "Finance and Banking (B.Com/B.A. Economics) - Explore investment roles.",
                "Actuarial Science - Risk management and statistics."
            );
        } else if ("arts".equals(stream)) {
            return List.of(
                "Law (L.L.B.) - Focus on CLAT and other entrance tests.",
                "Journalism and Mass Communication - Media and creative roles.",
                "Civil Services (UPSC) - Preparation for competitive governmental roles.",
                "Design (B.Des) / Liberal Arts - Creativity and critical thinking."
            );
        }
        return Collections.emptyList();
    }
}
