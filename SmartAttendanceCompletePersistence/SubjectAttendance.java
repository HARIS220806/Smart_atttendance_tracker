
import java.util.*;

class SubjectAttendance {
    private String subjectName;
    private List<MonthlyRecord> records;

    public SubjectAttendance(String subjectName) {
        this.subjectName = subjectName;
        records = new ArrayList<>();
    }

    public String getSubjectName() { return subjectName; }
    public List<MonthlyRecord> getRecords() { return records; }

    public double calculatePercentage(int attended, int total) {
        if (total == 0) return 0;
        return (attended * 100.0) / total;
    }

    public void generateReport() {
        System.out.println("\nSubject: " + subjectName);
        for (MonthlyRecord r : records) {
            double percent = calculatePercentage(r.getAttendedClasses(), r.getTotalClasses());
            System.out.println(r.getMonth() + " -> " + percent + "%");
        }
    }
}
