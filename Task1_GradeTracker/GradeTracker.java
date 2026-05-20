
import java.util.*;

public class GradeTracker {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== STUDENT GRADE TRACKER ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Reports");
            System.out.println("3. Class Summary");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewReports(); break;
                case 3: classSummary(); break;
                case 4: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void addStudent() {
        System.out.print("Student Name: ");
        String name = sc.nextLine();
        System.out.print("Number of subjects: ");
        int n = sc.nextInt();
        int[] grades = new int[n];
        
        for (int i = 0; i < n; i++) {
            System.out.print("Subject " + (i+1) + " grade (0-100): ");
            grades[i] = sc.nextInt();
        }
        students.add(new Student(name, grades));
        System.out.println("✅ Student added!");
    }
    
    private static void viewReports() {
        if (students.isEmpty()) {
            System.out.println("No students yet!");
            return;
        }
        for (Student s : students) {
            System.out.println("\n📘 " + s.getName());
            System.out.println("   Average: " + String.format("%.2f", s.getAverage()));
            System.out.println("   Highest: " + s.getHighest());
            System.out.println("   Lowest: " + s.getLowest());
        }
    }
    
    private static void classSummary() {
        if (students.isEmpty()) {
            System.out.println("No students yet!");
            return;
        }
        double totalAvg = 0;
        int overallHighest = 0, overallLowest = 100;
        
        for (Student s : students) {
            totalAvg += s.getAverage();
            if (s.getHighest() > overallHighest) overallHighest = s.getHighest();
            if (s.getLowest() < overallLowest) overallLowest = s.getLowest();
        }
        
        System.out.println("\n📊 CLASS SUMMARY");
        System.out.println("Class Average: " + String.format("%.2f", totalAvg / students.size()));
        System.out.println("Overall Highest Score: " + overallHighest);
        System.out.println("Overall Lowest Score: " + overallLowest);
    }
}