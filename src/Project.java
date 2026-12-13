import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Проект. Жизненный цикл: PLANNED -> ACTIVE -> FINISHED. */
public class Project {
    private final String name;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private ProjectState state = ProjectState.PLANNED;
    private final List<Participation> participations = new ArrayList<>();

    public Project(String name, LocalDate startDate, LocalDate endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    /** PLANNED -> ACTIVE */
    public void begin() {
        if (state != ProjectState.PLANNED)
            throw new IllegalStateException("Начать можно только запланированный проект (сейчас " + state + ")");
        state = ProjectState.ACTIVE;
    }

    /** ACTIVE -> FINISHED */
    public void finish() {
        if (state != ProjectState.ACTIVE)
            throw new IllegalStateException("Завершить можно только активный проект (сейчас " + state + ")");
        state = ProjectState.FINISHED;
    }

    public ProjectState getState() { return state; }
    public String getName() { return name; }
    public void addParticipation(Participation p) { participations.add(p); }

    public void printInfo() {
        System.out.println("Проект \"" + name + "\" [" + state + "], " + startDate + " .. " + endDate);
        for (Participation p : participations)
            System.out.println("    " + p.getResearcher().getName() + " — " + p.getHours() + " ч.");
    }
}
