import java.util.*;
import java.time.LocalDate;

public class Lecturer extends ResearchAssociate {
    private final Set<Course> courses = new LinkedHashSet<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy, Institute institute, Course course) {
        super(ssNo, name, email, fieldOfStudy, institute);
        teach(course);
    }

    public void teach(Course course) {
        courses.add(Objects.requireNonNull(course));
    }

    public Set<Course> getCourses() {
        return Collections.unmodifiableSet(courses);
    }
}
