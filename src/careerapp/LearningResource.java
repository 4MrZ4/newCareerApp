/*
name: Ashley Hare
student id: 2507030
*/
package careerapp;

// Create the resource the student needs and gives them a link to it
public class LearningResource {
    private int resourceId;
    private String title;
    private String link;
    private Skill skill;

    public LearningResource(int resourceId, String title, String link, Skill skill) {
        this.resourceId = resourceId;
        this.title = title;
        this.link = link;
        this.skill = skill;
    }

    public int getResourceId() { return resourceId; }
    public void setResourceId(int resourceId) { this.resourceId = resourceId; }

    public String getTitle() { return title; }
    public void setTitle(String title) throws ValidationException {
        Validator.checkNotBlank(title, "Title");
        this.title = title;
    }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }

    public Skill getSkill() { return skill; }
    public void setSkill(Skill skill) { this.skill = skill; }
}