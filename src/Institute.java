import java.util.ArrayList;
import java.util.List;

/** Кафедра. */
public class Institute {
    private final String name;
    private final String address;
    private final List<ResearchAssociate> researchers = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void addResearcher(ResearchAssociate r) {
        if (!researchers.contains(r)) {
            researchers.add(r);
            r.attachToInstitute(this);
        }
    }

    public String getName() { return name; }

    public void printInfo() {
        System.out.println("  Кафедра \"" + name + "\", адрес: " + address);
        for (ResearchAssociate r : researchers) System.out.println("    сотрудник: " + r.getName());
    }
}
