import java.util.*;
import java.time.LocalDate;

public class Course {
    private final int id;
    private final String name;
    private final float hours;

    public Course(int id, String name, float hours) {
        if (id <= 0 || name.isBlank() || !Float.isFinite(hours) || hours <= 0) throw new IllegalArgumentException("Некорректный курс");
        this.id = id; this.name = name; this.hours = hours;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getHours() {
        return hours;
    }
}
