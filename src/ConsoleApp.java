import java.util.*;
import java.time.LocalDate;

public class ConsoleApp {
    private final University university;
    private final Scanner input;

    public ConsoleApp(University university, Scanner input) {
        this.university = university; this.input = input;
    }

    public void run() {
        while (true) {
            System.out.println("\n1. Справочник | 2. Назначить проект | 3. Прикрепить к кафедре | 4. Назначить курс | 0. Выход");
            if (!input.hasNextLine()) return;
            String command = input.nextLine();
            try {
                switch (command) {
                    case "1" -> System.out.print(university.describe());
                    case "2" -> assignProject();
                    case "3" -> { university.attachResearcher(readInt("Код сотрудника"), read("Название кафедры")); System.out.println("Кафедра назначена"); }
                    case "4" -> { university.assignCourse(readInt("Код преподавателя"), readInt("ID курса")); System.out.println("Курс назначен"); }
                    case "0" -> { return; }
                    default -> System.out.println("Неизвестная команда");
                }
            } catch (IllegalArgumentException ex) { System.out.println("Ошибка: " + ex.getMessage()); }
        }
    }

    private void assignProject() {
        int ssNo = readInt("Код сотрудника");
        String project = read("Название проекта");
        int hours = readInt("Количество часов");
        try {
            university.assignProject(ssNo, project, hours);
            System.out.println("Участие зарегистрировано");
        } catch (IllegalArgumentException ex) { System.out.println("Ошибка: " + ex.getMessage()); }
    }

    private String read(String prompt) {
        System.out.print(prompt + ": "); return input.nextLine();
    }

    private int readInt(String prompt) {
        return Integer.parseInt(read(prompt));
    }

    public static void main(String[] args) {
        University university = new University("Демонстрационный университет");
        Institute i = new Institute("ИС", "Корпус 1");
        Institute j = new Institute("ПИ", "Корпус 2");
        Employee dean = new AdministrativeEmployee(101, "Анна Орлова", "dean@example.org");
        Course course = new Course(201, "UML", 4);
        Course other = new Course(202, "Java", 6);
        ResearchAssociate r = new ResearchAssociate(102, "Иван Петров", "research@example.org", "Информационные системы", i);
        Lecturer l = new Lecturer(103, "Мария Соколова", "lecturer@example.org", "Программирование", j, course);
        university.addEmployee(dean); university.addEmployee(r); university.addEmployee(l);
        Faculty faculty = new Faculty("Компьютерные науки", dean, i); faculty.addInstitute(j); university.addFaculty(faculty);
        university.addCourse(course); university.addCourse(other);
        university.addProject(new Project("Цифровой университет", LocalDate.of(2026, 9, 1), LocalDate.of(2027, 6, 30)));
        new ConsoleApp(university, new Scanner(System.in)).run();
    }
}
