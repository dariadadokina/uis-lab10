import java.util.ArrayList;
import java.util.List;

/** Научный сотрудник. */
public class ResearchAssociate extends Employee {
    private final String fieldOfStudy;
    private final List<Institute> institutes = new ArrayList<>();
    private final List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    /** Прикрепить к кафедре (агрегация, 1..* кафедр). */
    public void attachToInstitute(Institute i) {
        if (!institutes.contains(i)) {
            institutes.add(i);
            i.addResearcher(this);
        }
    }

    /** Включить в проект на заданное число часов. Нельзя участвовать в завершённом проекте. */
    public Participation joinProject(Project p, int hours) {
        if (p.getState() == ProjectState.FINISHED) {
            throw new IllegalStateException("Проект \"" + p.getName() + "\" уже завершён");
        }
        Participation pt = new Participation(this, p, hours);
        p.addParticipation(pt);
        addParticipation(pt);
        return pt;
    }

    public void addParticipation(Participation p) { participations.add(p); }

    public String getFieldOfStudy() { return fieldOfStudy; }
    public List<Institute> getInstitutes() { return institutes; }

    @Override
    public String getRole() { return "Научный сотрудник"; }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("    область исследований: " + fieldOfStudy);
        for (Institute i : institutes) System.out.println("    кафедра: " + i.getName());
        for (Participation pt : participations)
            System.out.println("    проект: " + pt.getProject().getName() + ", часов: " + pt.getHours());
    }
}
