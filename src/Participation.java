/** Участие научного сотрудника в проекте (ассоциативный класс, атрибут hours). */
public class Participation {
    private final ResearchAssociate researcher;
    private final Project project;
    private final int hours;

    public Participation(ResearchAssociate r, Project p, int hours) {
        this.researcher = r;
        this.project = p;
        this.hours = hours;
    }

    public ResearchAssociate getResearcher() { return researcher; }
    public Project getProject() { return project; }
    public int getHours() { return hours; }
}
