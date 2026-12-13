import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Консольный интерфейс. Пункты меню соответствуют прецедентам на use case диаграмме. */
public class Main {
    private static final University uni = new University("Воронежский государственный университет");
    private static final List<Faculty> faculties = new ArrayList<>();
    private static final List<Institute> institutes = new ArrayList<>();
    private static final List<Employee> employees = new ArrayList<>();
    private static final List<Course> courses = new ArrayList<>();
    private static final List<Project> projects = new ArrayList<>();
    private static Scanner in;
    private static boolean echo;   // показывать вводимые значения (для запуска из файла)

    public static void main(String[] args) {
        in = new Scanner(System.in);
        echo = args.length > 0 && args[0].equals("--echo");
        printMenu();
        while (true) {
            String choice = ask("Выбор (m - показать меню)");
            if (choice == null) break;
            try {
                switch (choice.trim()) {
                    case "1": addFaculty(); break;
                    case "2": addInstitute(); break;
                    case "3": registerEmployee(); break;
                    case "4": assignDean(); break;
                    case "5": attachResearcher(); break;
                    case "6": createCourse(); break;
                    case "7": assignLecturer(); break;
                    case "8": createProject(); break;
                    case "9": manageProject(); break;
                    case "10": joinProject(); break;
                    case "11": uni.printInfo(); break;
                    case "m": printMenu(); break;
                    case "0": System.out.println("До свидания!"); return;
                    default: System.out.println("Неизвестный пункт меню");
                }
            } catch (RuntimeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("--- Университетская информационная система ---");
        System.out.println(" 1  Добавить факультет");
        System.out.println(" 2  Добавить кафедру к факультету");
        System.out.println(" 3  Зарегистрировать сотрудника");
        System.out.println(" 4  Назначить декана");
        System.out.println(" 5  Прикрепить научного сотрудника к кафедре");
        System.out.println(" 6  Создать курс");
        System.out.println(" 7  Назначить преподавателя на курс");
        System.out.println(" 8  Создать проект");
        System.out.println(" 9  Управлять состоянием проекта (начать / завершить)");
        System.out.println("10  Включить научного сотрудника в проект");
        System.out.println("11  Просмотреть информацию об университете");
        System.out.println(" 0  Выход");
    }

    // ---------- прецеденты ----------

    private static void addFaculty() {
        Faculty f = new Faculty(ask("Название факультета"));
        uni.addFaculty(f);
        faculties.add(f);
        System.out.println("Факультет добавлен.");
    }

    private static void addInstitute() {
        Faculty f = pick("Факультет", faculties);
        Institute i = new Institute(ask("Название кафедры"), ask("Адрес кафедры"));
        f.addInstitute(i);
        institutes.add(i);
        System.out.println("Кафедра добавлена.");
    }

    private static void registerEmployee() {
        String type = ask("Тип (1 - административный, 2 - научный, 3 - преподаватель)");
        int ssNo = Integer.parseInt(ask("Социальный код (число)"));
        String name = ask("Имя");
        String email = ask("E-mail");
        Employee e;
        if ("1".equals(type)) {
            e = new AdministrativeEmployee(ssNo, name, email);
        } else {
            String field = ask("Область исследований");
            e = "3".equals(type) ? new Lecturer(ssNo, name, email, field)
                                 : new ResearchAssociate(ssNo, name, email, field);
        }
        uni.addEmployee(e);
        employees.add(e);
        System.out.println("Сотрудник зарегистрирован: " + e.getRole() + " " + e.getName());
    }

    private static void assignDean() {
        Faculty f = pick("Факультет", faculties);
        Employee e = pick("Сотрудник", employees);
        f.setDean(e);
        System.out.println(e.getName() + " назначен деканом факультета \"" + f.getName() + "\".");
    }

    private static void attachResearcher() {
        ResearchAssociate r = pick("Научный сотрудник", researchers());
        Institute i = pick("Кафедра", institutes);
        r.attachToInstitute(i);
        System.out.println(r.getName() + " прикреплён к кафедре \"" + i.getName() + "\".");
    }

    private static void createCourse() {
        int id = Integer.parseInt(ask("Номер курса (ID)"));
        String name = ask("Название");
        float hours = Float.parseFloat(ask("Часов в неделю"));
        courses.add(new Course(id, name, hours));
        System.out.println("Курс создан.");
    }

    private static void assignLecturer() {
        Lecturer l = pick("Преподаватель", lecturers());
        Course c = pick("Курс", courses);
        l.addCourse(c);
        System.out.println(l.getName() + " ведёт курс \"" + c.getName() + "\".");
    }

    private static void createProject() {
        String name = ask("Название проекта");
        LocalDate start = LocalDate.parse(ask("Дата начала (ГГГГ-ММ-ДД)"));
        LocalDate end = LocalDate.parse(ask("Дата окончания (ГГГГ-ММ-ДД)"));
        projects.add(new Project(name, start, end));
        System.out.println("Проект создан (состояние PLANNED).");
    }

    private static void manageProject() {
        Project p = pick("Проект", projects);
        String action = ask("Действие (1 - начать, 2 - завершить)");
        if ("1".equals(action)) p.begin(); else p.finish();
        System.out.println("Проект \"" + p.getName() + "\" теперь в состоянии " + p.getState() + ".");
    }

    private static void joinProject() {
        ResearchAssociate r = pick("Научный сотрудник", researchers());
        Project p = pick("Проект", projects);
        int hours = Integer.parseInt(ask("Количество часов"));
        r.joinProject(p, hours);
        System.out.println(r.getName() + " включён в проект \"" + p.getName() + "\" на " + hours + " ч.");
    }

    // ---------- вспомогательные методы ----------

    private static List<ResearchAssociate> researchers() {
        List<ResearchAssociate> res = new ArrayList<>();
        for (Employee e : employees) if (e instanceof ResearchAssociate) res.add((ResearchAssociate) e);
        return res;
    }

    private static List<Lecturer> lecturers() {
        List<Lecturer> res = new ArrayList<>();
        for (Employee e : employees) if (e instanceof Lecturer) res.add((Lecturer) e);
        return res;
    }

    private static String ask(String prompt) {
        System.out.print(prompt + ": ");
        if (!in.hasNextLine()) return null;
        String line = in.nextLine();
        if (echo) System.out.println(line);   // эхо ввода при запуске: java Main --echo < run-input.txt
        return line;
    }

    private static <T> T pick(String title, List<T> list) {
        if (list.isEmpty()) throw new IllegalStateException("Список \"" + title + "\" пуст");
        System.out.println(title + ":");
        for (int i = 0; i < list.size(); i++) System.out.println("  " + (i + 1) + ") " + describe(list.get(i)));
        int idx = Integer.parseInt(ask("Номер")) - 1;
        if (idx < 0 || idx >= list.size()) throw new IllegalArgumentException("Нет такого номера");
        return list.get(idx);
    }

    private static String describe(Object o) {
        if (o instanceof Faculty) return ((Faculty) o).getName();
        if (o instanceof Institute) return ((Institute) o).getName();
        if (o instanceof Employee) return ((Employee) o).getRole() + " " + ((Employee) o).getName();
        if (o instanceof Course) return ((Course) o).getName();
        if (o instanceof Project) return ((Project) o).getName() + " [" + ((Project) o).getState() + "]";
        return o.toString();
    }
}
