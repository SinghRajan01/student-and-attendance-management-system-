import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);
        
        manager.addStudent("S101", "Alice Smith");
        manager.updateGrade("S101", "Math", 95.0);
        manager.markAttendance("S101", true);

        System.out.println("--- Student Management System ---");
        manager.displayAll();
        
        manager.exportToCSV("academic_report.csv");
        
        System.out.println("\nSystem initialized. Closing...");
        scanner.close();
    }
}
