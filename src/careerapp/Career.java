/*
name: Ashley Hare
student id: 2507030
*/
package careerapp;

import java.util.ArrayList;
import java.util.List;

// Define the career and the skills it needs
public class Career {
    private int careerId;
    private String title;
    private String description;
    private String category;
    private final List<CareerSkill> requiredSkills = new ArrayList<>();

    public Career(int careerId, String title, String description, String category) {
        this.careerId = careerId;
        this.title = title;
        this.description = description;
        this.category = category;
    }

    public void addRequiredSkill(CareerSkill skill) { requiredSkills.add(skill); }
    public void removeRequiredSkill(CareerSkill skill) { requiredSkills.remove(skill); }
    public List<CareerSkill> getRequiredSkills() { return new ArrayList<>(requiredSkills); }

    public int getCareerId() { return careerId; }
    public void setCareerId(int careerId) { this.careerId = careerId; }

    public String getTitle() { return title; }
    public void setTitle(String title) throws ValidationException {
        Validator.checkNotBlank(title, "Title");
        this.title = title;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) throws ValidationException {
        Validator.checkNotBlank(category, "Category");
        this.category = category;
    }
}