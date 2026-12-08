/*
name: Ashley Hare
student id: 2507030
*/
package careerapp;

// Matches skills level to what a certain career needs
public class CareerSkill {
    private final Skill skill;
    private int requiredLevel;

    public CareerSkill(Skill skill, int requiredLevel) throws ValidationException {
        checkLevel(requiredLevel);
        this.skill = skill;
        this.requiredLevel = requiredLevel;
    }

    public Skill getSkill() { return skill; }
    public int getRequiredLevel() { return requiredLevel; }

    public void setRequiredLevel(int requiredLevel) throws ValidationException {
        checkLevel(requiredLevel);
        this.requiredLevel = requiredLevel;
    }

    private static void checkLevel(int level) throws ValidationException {
        if (level < StudentSkill.MIN_RATING || level > StudentSkill.MAX_RATING) {
            throw new ValidationException("Required level must be between "
                    + StudentSkill.MIN_RATING + " and " + StudentSkill.MAX_RATING);
        }
    }
}