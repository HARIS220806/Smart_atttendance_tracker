
import java.io.*;
import java.util.*;

class FileHandler {
    private static final String FILE_NAME = "data.txt";

    public static void save(Map<Integer, Student> students) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students.values()) {
                pw.println("STUDENT," + s.getId() + "," + s.getName());

                for (SubjectAttendance sa : s.getSubjects().values()) {
                    pw.println("SUBJECT," + s.getId() + "," + sa.getSubjectName());

                    for (MonthlyRecord r : sa.getRecords()) {
                        pw.println("RECORD," + s.getId() + "," + sa.getSubjectName() + "," +
                                   r.getMonth() + "," + r.getTotalClasses() + "," + r.getAttendedClasses());
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    public static Map<Integer, Student> load() {
        Map<Integer, Student> students = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");

                if (p[0].equals("STUDENT")) {
                    int id = Integer.parseInt(p[1]);
                    String name = p[2];
                    students.put(id, new Student(id, name));
                }
                else if (p[0].equals("SUBJECT")) {
                    int id = Integer.parseInt(p[1]);
                    String sub = p[2];

                    Student s = students.get(id);
                    if (s != null) {
                        s.getSubjects().put(sub, new SubjectAttendance(sub));
                    }
                }
                else if (p[0].equals("RECORD")) {
                    int id = Integer.parseInt(p[1]);
                    String sub = p[2];
                    String month = p[3];
                    int total = Integer.parseInt(p[4]);
                    int attended = Integer.parseInt(p[5]);

                    Student s = students.get(id);
                    if (s != null) {
                        SubjectAttendance sa = s.getSubjects().get(sub);
                        if (sa != null) {
                            sa.getRecords().add(new MonthlyRecord(month, total, attended));
                        }
                    }
                }
            }
        } catch (Exception e) {
            // first run
        }

        return students;
    }
}
