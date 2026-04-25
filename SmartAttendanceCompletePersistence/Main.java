
import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Map<Integer, Student> students = FileHandler.load();

    static Student loggedInStudent = null;
    static boolean isAdminLoggedIn = false;

    public static void main(String[] args) {
        while (true) {
            if (!isAdminLoggedIn && loggedInStudent == null) showMainMenu();
            else if (isAdminLoggedIn) showAdminMenu();
            else showStudentMenu();
        }
    }

    static void showMainMenu() {
        System.out.println("\n1. Admin Login\n2. Student Login\n3. Exit");
        int ch = sc.nextInt(); sc.nextLine();

        if (ch == 1) adminLogin();
        else if (ch == 2) studentLogin();
        else {
            FileHandler.save(students);
            System.exit(0);
        }
    }

    static void adminLogin() {
        System.out.print("Password: ");
        if (sc.nextLine().equals("admin123")) {
            isAdminLoggedIn = true;
        }
    }

    static void showAdminMenu() {
        System.out.println("\n1. Add Students\n2. View Students\n3. Save & Logout");
        int ch = sc.nextInt(); sc.nextLine();

        if (ch == 1) addStudentsBulk();
        else if (ch == 2) viewStudents();
        else {
            FileHandler.save(students);
            isAdminLoggedIn = false;
        }
    }

    static void addStudentsBulk() {
        System.out.println("Enter: ID-Name,ID-Name");
        String input = sc.nextLine();

        for (String s : input.split(",")) {
            String[] p = s.split("-");
            int id = Integer.parseInt(p[0].trim());
            String name = p[1].trim();

            students.put(id, new Student(id, name));
        }
    }

    static void viewStudents() {
        for (Student s : students.values()) {
            System.out.println(s.getId() + " - " + s.getName());
        }
    }

    static void studentLogin() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt(); sc.nextLine();

        if (students.containsKey(id)) {
            loggedInStudent = students.get(id);
        }
    }

    static void showStudentMenu() {
        System.out.println("\n1. Add Attendance\n2. View Report\n3. Logout");
        int ch = sc.nextInt(); sc.nextLine();

        if (ch == 1) addSubjects();
        else if (ch == 2) viewReport();
        else {
            FileHandler.save(students);
            loggedInStudent = null;
        }
    }

    static void addSubjects() {
        System.out.print("Subject: ");
        String sub = sc.nextLine();

        System.out.print("Month: ");
        String month = sc.nextLine();

        System.out.print("Total: ");
        int total = sc.nextInt();

        System.out.print("Attended: ");
        int attended = sc.nextInt();
        sc.nextLine();

        SubjectAttendance sa = loggedInStudent.getSubjects().get(sub);

        if (sa == null) {
            sa = new SubjectAttendance(sub);
            loggedInStudent.getSubjects().put(sub, sa);
        }

        sa.getRecords().add(new MonthlyRecord(month, total, attended));
    }

    static void viewReport() {
        for (SubjectAttendance sa : loggedInStudent.getSubjects().values()) {
            sa.generateReport();
        }
    }
}
