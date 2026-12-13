import java.util.ArrayList;
import java.util.List;

/** Факультет: состоит из кафедр (композиция), возглавляется деканом. */
public class Faculty {
    private final String name;
    private Employee dean;
    private final List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) { this.name = name; }

    public void addInstitute(Institute i) { institutes.add(i); }

    public void setDean(Employee dean) {
        if (this.dean != null) this.dean.setLedFaculty(null);
        this.dean = dean;
        dean.setLedFaculty(this);
    }

    public Employee getDean() { return dean; }
    public String getName() { return name; }

    public void printInfo() {
        System.out.println("Факультет \"" + name + "\", декан: " + (dean != null ? dean.getName() : "не назначен"));
        for (Institute i : institutes) i.printInfo();
    }
}
