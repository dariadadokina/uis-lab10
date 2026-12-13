import java.util.ArrayList;
import java.util.List;

/** Учебный курс. */
public class Course {
    private final int id;
    private final String name;
    private final float weeklyHours;
    private final List<Lecturer> lecturers = new ArrayList<>();

    public Course(int id, String name, float weeklyHours) {
        this.id = id;
        this.name = name;
        this.weeklyHours = weeklyHours;
    }

    public void addLecturer(Lecturer l) {
        if (!lecturers.contains(l)) {
            lecturers.add(l);
            l.addCourse(this);
        }
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public void printInfo() {
        System.out.print("Курс #" + id + " \"" + name + "\", часов в неделю: " + weeklyHours + ", преподаватели:");
        if (lecturers.isEmpty()) System.out.print(" нет");
        for (Lecturer l : lecturers) System.out.print(" " + l.getName() + ";");
        System.out.println();
    }
}
