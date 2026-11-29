import java.util.List;
import java.util.Scanner;

/** Console interface for the Student Grade Tracker. */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final GradeTracker TRACKER = new GradeTracker();

    public static void main(String[] args) {
        System.out.println("=== Student Grade Tracker ===");
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> updateGrade();
                    case 3 -> removeStudent();
                    case 4 -> printSummaryReport();
                    case 5 -> running = false;
                    default -> System.out.println("Invalid option. Please choose 1-5.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n1. Add student");
        System.out.println("2. Update student grade");
        System.out.println("3. Remove student");
        System.out.println("4. View summary report");
        System.out.println("5. Exit");
    }

    private static void addStudent() {
        System.out.print("Student name: ");
        String name = SCANNER.nextLine();
        double grade = readDouble("Grade (0-100): ");
        Student s = TRACKER.addStudent(name, grade);
        System.out.printf("Added %s with ID %d.%n", s.getName(), s.getId());
    }

    private static void updateGrade() {
        int id = readInt("Student ID: ");
        double grade = readDouble("New grade (0-100): ");
        TRACKER.updateGrade(id, grade);
        System.out.println("Grade updated.");
    }

    private static void removeStudent() {
        int id = readInt("Student ID to remove: ");
        TRACKER.removeStudent(id);
        System.out.println("Student removed.");
    }

    private static void printSummaryReport() {
        if (TRACKER.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }
        List<Student> students = TRACKER.getStudents();
        System.out.println("\n----------- SUMMARY REPORT -----------");
        System.out.printf("%-4s %-20s %-8s %-6s%n", "ID", "Name", "Grade", "Letter");
        for (Student s : students) {
            System.out.printf("%-4d %-20s %-8.2f %-6s%n",
                    s.getId(), s.getName(), s.getGrade(), s.getLetterGrade());
        }
        System.out.println("--------------------------------------");
        System.out.printf("Total students : %d%n", students.size());
        System.out.printf("Average grade  : %.2f%n", TRACKER.average());
        TRACKER.highest().ifPresent(s ->
                System.out.printf("Highest score  : %.2f (%s)%n", s.getGrade(), s.getName()));
        TRACKER.lowest().ifPresent(s ->
                System.out.printf("Lowest score   : %.2f (%s)%n", s.getGrade(), s.getName()));
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(SCANNER.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(SCANNER.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
