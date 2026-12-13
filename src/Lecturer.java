import java.util.ArrayList;
import java.util.List;

/** Преподаватель — научный сотрудник, который ведёт курсы. */
public class Lecturer extends ResearchAssociate {
    private final List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public void addCourse(Course c) {
        if (!courses.contains(c)) {
            courses.add(c);
            c.addLecturer(this);
        }
    }

    @Override
    public String getRole() { return "Преподаватель"; }

    @Override
    public void printInfo() {
        super.printInfo();
        for (Course c : courses) System.out.println("    курс: " + c.getName());
    }
}
