import java.time.LocalDate;

/** Короткий демонстрационный запуск модели (без ввода с клавиатуры). */
public class Demo {
    public static void main(String[] args) {
        University uni = new University("Воронежский государственный университет");

        Faculty fkn = new Faculty("Факультет компьютерных наук");
        Institute kafedra = new Institute("Кафедра программирования", "г. Воронеж, Университетская пл., 1");
        fkn.addInstitute(kafedra);
        uni.addFaculty(fkn);

        ResearchAssociate petrov = new ResearchAssociate(1001, "Иван Петров", "petrov@vsu.ru", "Базы данных");
        Lecturer sidorova = new Lecturer(1002, "Мария Сидорова", "sidorova@vsu.ru", "Искусственный интеллект");
        AdministrativeEmployee kuznetsov = new AdministrativeEmployee(1003, "Олег Кузнецов", "kuznetsov@vsu.ru");
        uni.addEmployee(petrov);
        uni.addEmployee(sidorova);
        uni.addEmployee(kuznetsov);

        fkn.setDean(kuznetsov);
        petrov.attachToInstitute(kafedra);
        sidorova.attachToInstitute(kafedra);

        Course course = new Course(101, "Проектирование информационных систем", 2);
        sidorova.addCourse(course);

        Project project = new Project("Умный кампус", LocalDate.of(2026, 9, 1), LocalDate.of(2027, 6, 30));
        project.begin();
        petrov.joinProject(project, 120);
        sidorova.joinProject(project, 80);

        uni.printInfo();
        course.printInfo();
        project.printInfo();

        project.finish();
        System.out.println("Проект завершён, состояние: " + project.getState());
        try {
            petrov.joinProject(project, 10);
        } catch (IllegalStateException e) {
            System.out.println("Ошибка (так и должно быть): " + e.getMessage());
        }
    }
}
