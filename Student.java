import java.io.Serializable;
import java.util.*;

public class Student implements Serializable {
    private String id;
    private String name;
    private Map<String, Double> grades; // Subject -> Score
    private int totalClasses;
    private int attendedClasses;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new HashMap<>();
        this.totalClasses = 0;
        this.attendedClasses = 0;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    
    public void addGrade(String subject, double score) {
        grades.put(subject, score);
    }

    public void recordAttendance(boolean present) {
        totalClasses++;
        if (present) attendedClasses++;
    }

    public double getAttendancePercentage() {
        if (totalClasses == 0) return 0.0;
        return (double) attendedClasses / totalClasses * 100;
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) return 0.0;
        return grades.values().stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | GPA: %.2f | Attendance: %.1f%%", 
                id, name, getAverageGrade(), getAttendancePercentage());
    }

    public Map<String, Double> getGrades() { return grades; }
}