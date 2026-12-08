package careerapp;

/** A career adviser who manages careers */
public class CareerAdviser extends User {

    public CareerAdviser(int userId, String name, String email, String password) {
        super(userId, name, email, password, Role.CAREER_ADVISER);
    }

    @Override
    public String getDashboardName() {
        return "AdviserDashboard";
    }
}