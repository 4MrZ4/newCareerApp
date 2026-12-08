/*
name: Ashley Hare
student id: 2507030
*/
package careerapp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class ShortlistManager {
    private final Map<Integer, List<Career>> shortlists = new HashMap<>();

    public void addCareer(Student student, Career career) throws ValidationException {
        List<Career> shortlist = getShortlist(student);
        for (Career saved : shortlist) {
            if (saved.getCareerId() == career.getCareerId()) {
                throw new ValidationException(career.getTitle() + " is already in your shortlist");
            }
        }
        shortlist.add(career);
        shortlists.put(student.getUserId(), shortlist);
    }

    public void removeCareer(Student student, Career career) {
        List<Career> remaining = new ArrayList<>();
        for (Career saved : getShortlist(student)) {
            if (saved.getCareerId() != career.getCareerId()) {
                remaining.add(saved);
            }
        }
        shortlists.put(student.getUserId(), remaining);
    }


    public List<Career> getShortlist(Student student) {
        if (!shortlists.containsKey(student.getUserId())) {
            return new ArrayList<>();
        }
        return new ArrayList<>(shortlists.get(student.getUserId()));
    }
}