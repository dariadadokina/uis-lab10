import java.util.ArrayList;
import java.util.List;

/** Университет: факультеты (композиция) и сотрудники (агрегация). */
public class University {
    private final String name;
    private final List<Faculty> faculties = new ArrayList<>();
    private final List<Employee> employees = new ArrayList<>();

    public University(String name) { this.name = name; }

    public void addFaculty(Faculty f) { faculties.add(f); }
    public void addEmployee(Employee e) { employees.add(e); }
    public int getEmployeeCount() { return Employee.getCounter(); }

    public void printInfo() {
        System.out.println("=== " + name + " ===");
        System.out.println("Число сотрудников: " + getEmployeeCount());
        for (Faculty f : faculties) f.printInfo();
        for (Employee e : employees) e.printInfo();
    }
}
