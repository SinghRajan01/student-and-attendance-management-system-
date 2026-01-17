import java.io.*;
import java.util.*;

public class StudentManager {
    private Map<String, Student> studentMap = new HashMap<>();

    public void addStudent(String id, String name) {
        if (studentMap.containsKey(id)) {
            System.out.println("Error: Student ID already exists.");
            return;
        }
        studentMap.put(id, new Student(id, name));
        System.out.println("Student added successfully.");
    }

    public void markAttendance(String id, boolean present) {
        Student s = studentMap.get(id);
        if (s != null) {
            s.recordAttendance(present);
        } else {
            System.out.println("Student not found.");
        }
    }

    public void updateGrade(String id, String subject, double score) {
        try {
            if (score < 0 || score > 100) throw new IllegalArgumentException("Score must be 0-100.");
            Student s = studentMap.get(id);
            if (s != null) {
                s.addGrade(subject, score);
            } else {
                System.out.println("Student not found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }

    public void exportToCSV(String filename) {
        try (PrintWriter writer = new PrintWriter(new File(filename))) {
            writer.println("ID,Name,AverageGrade,Attendance %");
            for (Student s : studentMap.values()) {
                writer.printf("%s,%s,%.2f,%.2f%%\n", 
                    s.getId(), s.getName(), s.getAverageGrade(), s.getAttendancePercentage());
            }
            System.out.println("Report exported to " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("Error exporting file: " + e.getMessage());
        }
    }

    public void displayAll() {
        studentMap.values().forEach(System.out::println);
    }
}
