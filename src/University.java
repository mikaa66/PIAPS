import java.util.*;
import java.time.LocalDate;

public class University {
    private final String name;
    private final List<Faculty> faculties = new ArrayList<>();
    private final Map<Integer, Employee> employees = new LinkedHashMap<>();
    private final Map<String, Project> projects = new LinkedHashMap<>();
    private final Map<Integer, Course> courses = new LinkedHashMap<>();
    private final List<Participation> participations = new ArrayList<>();

    public University(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getEmployeeCount() {
        return employees.size();
    }

    public void addEmployee(Employee employee) {
        if (employees.putIfAbsent(employee.getSsNo(), employee) != null) throw new IllegalArgumentException("Социальный код уже существует");
    }

    public void addFaculty(Faculty faculty) {
        if (employees.get(faculty.getDean().getSsNo()) != faculty.getDean()) throw new IllegalArgumentException("Декан не зарегистрирован");
        if (faculties.stream().anyMatch(f -> f.getName().equals(faculty.getName()) || f.getDean() == faculty.getDean())) throw new IllegalArgumentException("Факультет или декан уже назначен");
        faculties.add(faculty);
    }

    public void addProject(Project project) {
        if (projects.putIfAbsent(project.getName(), project) != null) throw new IllegalArgumentException("Проект уже существует");
    }

    public void addCourse(Course course) {
        if (courses.putIfAbsent(course.getId(), course) != null) throw new IllegalArgumentException("ID курса уже существует");
    }

    public ResearchAssociate findResearcher(int ssNo) {
        if (employees.get(ssNo) instanceof ResearchAssociate researcher) return researcher;
        throw new IllegalArgumentException("Научный сотрудник не найден");
    }

    public Project findProject(String name) {
        Project project = projects.get(name);
        if (project == null) throw new IllegalArgumentException("Проект не найден");
        return project;
    }

    public Institute findInstitute(String name) {
        return faculties.stream().flatMap(f -> f.getInstitutes().stream()).filter(i -> i.getName().equals(name)).findFirst().orElseThrow(() -> new IllegalArgumentException("Кафедра не найдена"));
    }

    public Participation assignProject(int ssNo, String projectName, int hours) {
        ResearchAssociate researcher = findResearcher(ssNo);
        Project project = findProject(projectName);
        if (participations.stream().anyMatch(p -> p.getResearcher() == researcher && p.getProject() == project)) throw new IllegalArgumentException("Сотрудник уже участвует в проекте");
        Participation participation = new Participation(researcher, project, hours);
        participations.add(participation);
        return participation;
    }

    public void attachResearcher(int ssNo, String instituteName) {
        findResearcher(ssNo).attachInstitute(findInstitute(instituteName));
    }

    public void assignCourse(int ssNo, int courseId) {
        if (!(findResearcher(ssNo) instanceof Lecturer lecturer)) throw new IllegalArgumentException("Сотрудник не преподаватель");
        Course course = courses.get(courseId);
        if (course == null) throw new IllegalArgumentException("Курс не найден");
        lecturer.teach(course);
    }

    public String describe() {
        StringBuilder out = new StringBuilder(name + " | Сотрудников: " + getEmployeeCount() + "\n");
        for (Faculty f : faculties) {
            out.append("Факультет: ").append(f.getName()).append("; декан: ").append(f.getDean().getName()).append("\n");
            for (Institute i : f.getInstitutes()) out.append("  Кафедра: ").append(i.getName()).append(" | ").append(i.getAddress()).append("\n");
        }
        for (Employee e : employees.values()) {
            out.append(e.getSsNo()).append(" | ").append(e.getName()).append(" | ").append(e.getEmail()).append(" | ").append(e.getClass().getSimpleName()).append("\n");
            if (e instanceof ResearchAssociate r) {
                out.append("  Исследования: ").append(r.getFieldOfStudy()).append("; кафедры: ").append(r.getInstitutes().stream().map(Institute::getName).toList()).append("\n");
                if (r instanceof Lecturer l) out.append("  Курсы: ").append(l.getCourses().stream().map(c -> c.getId() + " " + c.getName()).toList()).append("\n");
            }
        }
        for (Project p : projects.values()) out.append("Проект: ").append(p.getName()).append(" | ").append(p.getStart()).append(" — ").append(p.getEnd()).append("\n");
        for (Course c : courses.values()) out.append("Курс: ").append(c.getId()).append(" ").append(c.getName()).append(" | ").append(c.getHours()).append(" ч/нед\n");
        for (Participation p : participations) out.append("Участие: ").append(p.getResearcher().getName()).append(" → ").append(p.getProject().getName()).append(" | ").append(p.getHours()).append(" ч\n");
        return out.toString();
    }
}
