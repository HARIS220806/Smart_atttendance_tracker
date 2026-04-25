
import java.util.*;

class Student extends User {
    private Map<String, SubjectAttendance> subjects;

    public Student(int id, String name) {
        super(id, name);
        subjects = new HashMap<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Map<String, SubjectAttendance> getSubjects() { return subjects; }
}
