/*
name: Ashley Hare
student id: 2507030
*/
package careerapp;

import java.util.ArrayList;
import java.util.List;

// Most suitable career based on skills they have or don't have
public class Recommendation {
    private final Career career;
    private final int score;
    private final List<CareerSkill> matchedSkills;
    private final List<CareerSkill> skillGaps;
    private final List<LearningResource> resources;

    public Recommendation(Career career, int score, List<CareerSkill> matchedSkills,
                          List<CareerSkill> skillGaps, List<LearningResource> resources) {
        this.career = career;
        this.score = score;
        this.matchedSkills = matchedSkills;
        this.skillGaps = skillGaps;
        this.resources = resources;
    }

    public Career getCareer() { return career; }
    public int getScore() { return score; }
    public List<CareerSkill> getMatchedSkills() { return new ArrayList<>(matchedSkills); }
    public List<CareerSkill> getSkillGaps() { return new ArrayList<>(skillGaps); }
    public List<LearningResource> getResources() { return new ArrayList<>(resources); }
}