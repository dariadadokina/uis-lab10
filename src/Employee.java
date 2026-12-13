/** Сотрудник университета (абстрактный класс). */
public abstract class Employee {
    private static int counter = 0;      // общее число созданных сотрудников

    private final int ssNo;              // социальный код
    private final String name;
    private final String email;
    private Faculty ledFaculty;          // факультет, который сотрудник возглавляет (0..1)

    public Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        counter++;
    }

    public abstract String getRole();

    public static int getCounter() { return counter; }
    public int getSsNo() { return ssNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Faculty getLedFaculty() { return ledFaculty; }
    void setLedFaculty(Faculty f) { this.ledFaculty = f; }

    public void printInfo() {
        System.out.println(getRole() + ": " + name + " (ssNo=" + ssNo + ", " + email + ")"
                + (ledFaculty != null ? ", декан факультета \"" + ledFaculty.getName() + "\"" : ""));
    }
}
