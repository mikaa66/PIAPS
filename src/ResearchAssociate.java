import java.util.*;
import java.time.LocalDate;

public class ResearchAssociate extends Employee {
    private final String fieldOfStudy;
    private final Set<Institute> institutes = new LinkedHashSet<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy, Institute institute) {
        super(ssNo, name, email);
        if (fieldOfStudy.isBlank()) throw new IllegalArgumentException("Укажите область исследований");
        this.fieldOfStudy = fieldOfStudy; attachInstitute(institute);
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public void attachInstitute(Institute institute) {
        institutes.add(Objects.requireNonNull(institute));
    }

    public Set<Institute> getInstitutes() {
        return Collections.unmodifiableSet(institutes);
    }
}
