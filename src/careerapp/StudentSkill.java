package careerapp;

/** pairs a skill with a students proficiency rating */
public class StudentSkill {
    public static final int MIN_RATING = 1;
    public static final int MAX_RATING = 5;

    private final Skill skill;
    private int rating;

    public StudentSkill(Skill skill, int rating) throws ValidationException {
        checkRating(rating);
        this.skill = skill;
        this.rating = rating;
    }

    public Skill getSkill() { return skill; }
    public int getRating() { return rating; }

    public void setRating(int rating) throws ValidationException {
        checkRating(rating);
        this.rating = rating;
    }

    private static void checkRating(int rating) throws ValidationException {
        if (rating < MIN_RATING || rating > MAX_RATING) {
            throw new ValidationException("Rating must be between " + MIN_RATING + " and " + MAX_RATING);
        }
    }
}