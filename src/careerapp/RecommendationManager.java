/*
name: Ashley Hare
student id: 2507030
*/
package careerapp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class RecommendationManager {
    private final RecommendationEngine engine = new RecommendationEngine();
    private final Map<Integer, List<Recommendation>> savedRecommendations = new HashMap<>();


    public List<Recommendation> generate(Student student, List<Career> careers, List<LearningResource> resources)
            throws ValidationException {
        if (student.getSkills().isEmpty()) {
            throw new ValidationException("Add at least one skill to your profile first");
        }
        List<Recommendation> results = engine.recommend(student, careers, resources);
        savedRecommendations.put(student.getUserId(), results);
        return new ArrayList<>(results);
    }

    public List<Recommendation> viewStudentRecommendations(User viewer, Student student)
            throws AuthenticationException {
        if (viewer == null || viewer.getRole() != Role.CAREER_ADVISER) {
            throw new AuthenticationException("Only career advisers can view student recommendations");
        }
        if (!savedRecommendations.containsKey(student.getUserId())) {
            return new ArrayList<>();
        }
        return new ArrayList<>(savedRecommendations.get(student.getUserId()));
    }
}