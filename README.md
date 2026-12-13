# Лабораторная работа 10. UML-моделирование: «Университетская информационная система»

Выполнила: Дадокина Дарья, 4 группа

Модель научно-педагогического состава университета: факультеты, кафедры, сотрудники, проекты, курсы.
Реализация на Java, консольный интерфейс, набор согласованных UML-диаграмм.

## Структура репозитория

| Папка / файл | Содержимое |
|---|---|
| `model/` | UML-диаграммы (PNG) и их исходники (`.mmd` — Mermaid, `.svg` — диаграмма прецедентов) |
| `src/` | Исходный код на Java (`Demo.java` — демонстрация, `Main.java` — консольное меню) |
| `screenshots/` | Скриншот компиляции и выполнения, текстовый лог запуска меню |
| `run-input.txt` | Входные данные демонстрационного сценария |

## Шаги выполнения

1. **Классы.** University, Faculty, Institute, Employee (abstract), AdministrativeEmployee, ResearchAssociate, Lecturer, Course, Project, Participation (+ перечисление ProjectState).
2. **Атрибуты.** name, address, ssNo, email, fieldOfStudy, id, weeklyHours, startDate, endDate, hours; счётчик сотрудников `Employee.counter`.
3. **Отношения.**
   - Композиция: University ◆— Faculty, Faculty ◆— Institute.
   - Агрегация: University ◇— Employee, Institute ◇— ResearchAssociate.
   - Обобщение: Employee ← AdministrativeEmployee, Employee ← ResearchAssociate, ResearchAssociate ← Lecturer.
   - Ассоциации: декан «leads» (Employee 1 — 0..1 Faculty), Lecturer «teaches» Course (1..* — 1..*), ResearchAssociate — Project через ассоциативный класс Participation (hours).
4. **Методы** — см. диаграмму классов.
5. **Код и ввод/вывод** — `src/`, консольное меню (`Main.java`).
6. **Компиляция и запуск** — см. ниже.
7. **Диаграмма классов в точном соответствии с кодом** — `model/class-diagram.png` (сверена с `javap -private`).
8. **Поведенческие диаграммы** — прецеденты, последовательности, состояния.

## Диаграммы

### Диаграмма классов
![class](model/class-diagram.png)

### Диаграмма прецедентов
Моделируется единственная система «Университетская информационная система». Прецеденты — функции системы, а не алгоритмы; каждому соответствует пункт меню 1–11 в `Main.java`.

![usecase](model/usecase-diagram.png)

| Прецедент | Пункт меню | Реализующие методы |
|---|---|---|
| Добавить факультет | 1 | `University.addFaculty` |
| Добавить кафедру к факультету | 2 | `Faculty.addInstitute` |
| Зарегистрировать сотрудника | 3 | `University.addEmployee`, конструкторы |
| Назначить декана | 4 | `Faculty.setDean` |
| Прикрепить научного сотрудника к кафедре | 5 | `ResearchAssociate.attachToInstitute` |
| Создать курс | 6 | `Course(...)` |
| Назначить преподавателя на курс | 7 | `Lecturer.addCourse`, `Course.addLecturer` |
| Создать проект | 8 | `Project(...)` |
| Управлять состоянием проекта | 9 | `Project.begin`, `Project.finish` |
| Включить научного сотрудника в проект | 10 | `ResearchAssociate.joinProject` |
| Просмотреть информацию об университете | 11 | `printInfo()` во всех классах |

### Диаграммы последовательностей
Прецедент «Включить научного сотрудника в проект»:

![seq1](model/sequence-join-project.png)

Прецедент «Назначить преподавателя на курс»:

![seq2](model/sequence-assign-course.png)

### Диаграмма состояний (класс Project)
![state](model/state-project.png)

## Сборка и запуск

Требуется JDK 11+.

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
java -cp out Demo                          # короткая демонстрация модели
java -cp out Main                          # интерактивное консольное меню
java -cp out Main --echo < run-input.txt   # то же меню, ввод из файла
```

## Результат выполнения

![screenshot](screenshots/screenshot.png)
