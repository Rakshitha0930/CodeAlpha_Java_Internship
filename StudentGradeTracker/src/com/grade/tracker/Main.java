package com.grade.tracker;

import java.util.List;
import java.util.Scanner;

/**
 * Main application class providing a menu-driven interface.
 */
public class Main {
    private static GradeManager manager = new GradeManager();
    private static Scanner scanner = new Scanner(System.in);
    private static final String DATA_FILE = "students.dat";

    public static void main(String[] args) {
        System.out.println("Loading data...");
        manager.loadData(DATA_FILE);

        boolean running = true;
        while (running) {
            System.out.println("\n=================================");
            System.out.println("    STUDENT GRADE TRACKER");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Class Summary Report");
            System.out.println("7. View Rankings");
            System.out.println("8. Save Data");
            System.out.println("9. Exit");
            System.out.print("Select an option: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    manager.displayAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    displaySummary();
                    break;
                case 7:
                    manager.displayRankings();
                    break;
                case 8:
                    manager.saveData(DATA_FILE);
                    break;
                case 9:
                    System.out.println("Saving data before exiting...");
                    manager.saveData(DATA_FILE);
                    running = false;
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("ID cannot be empty.");
            return;
        }

        if (manager.getStudentById(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        Student student = new Student(id, name);
        addMarksToStudent(student);
        manager.addStudent(student);
    }

    private static void addMarksToStudent(Student student) {
        System.out.println("Enter subjects and marks (Type 'done' as subject to finish):");
        while (true) {
            System.out.print("Subject Name: ");
            String subject = scanner.nextLine().trim();
            if (subject.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Mark (0-100): ");
            try {
                int mark = Integer.parseInt(scanner.nextLine());
                if (mark < 0 || mark > 100) {
                    System.out.println("Mark must be between 0 and 100.");
                } else {
                    student.addSubjectMark(subject, mark);
                    System.out.println("Mark added.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid mark. Please enter an integer.");
            }
        }
    }

    private static void searchStudent() {
        System.out.print("Enter ID or Name to search: ");
        String query = scanner.nextLine().trim();
        List<Student> results = manager.searchStudent(query);
        
        if (results.isEmpty()) {
            System.out.println("No students found matching your query.");
        } else {
            System.out.println("--- Search Results ---");
            for (Student s : results) {
                System.out.println(s);
            }
        }
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        String id = scanner.nextLine().trim();
        Student student = manager.getStudentById(id);
        
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current Record:");
        System.out.println(student);
        
        System.out.println("\nOptions for update:");
        System.out.println("1. Update Name");
        System.out.println("2. Add/Update Subject Mark");
        System.out.println("3. Remove Subject");
        System.out.print("Select an option: ");
        
        try {
            int option = Integer.parseInt(scanner.nextLine());
            switch (option) {
                case 1:
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine().trim();
                    student.setName(newName);
                    System.out.println("Name updated.");
                    break;
                case 2:
                    System.out.print("Enter Subject Name: ");
                    String subject = scanner.nextLine().trim();
                    System.out.print("Enter Mark (0-100): ");
                    int mark = Integer.parseInt(scanner.nextLine());
                    student.addSubjectMark(subject, mark);
                    System.out.println("Mark updated.");
                    break;
                case 3:
                    System.out.print("Enter Subject Name to remove: ");
                    String subToRemove = scanner.nextLine().trim();
                    student.removeSubject(subToRemove);
                    System.out.println("Subject removed (if it existed).");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine().trim();
        if (manager.removeStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void displaySummary() {
        if (manager.getAllStudents().isEmpty()) {
            System.out.println("No students to display.");
            return;
        }

        System.out.println("\n--- Class Summary Report ---");
        System.out.printf("Total Students: %d\n", manager.getAllStudents().size());
        System.out.printf("Class Average Mark: %.2f\n", manager.getClassAverage());
        
        Student best = manager.getBestStudent();
        Student worst = manager.getWorstStudent();
        
        System.out.printf("Highest Marks: %s (Total: %d, Avg: %.2f)\n", 
            best.getName(), best.getTotalMarks(), best.getAverageMark());
        System.out.printf("Lowest Marks: %s (Total: %d, Avg: %.2f)\n", 
            worst.getName(), worst.getTotalMarks(), worst.getAverageMark());
    }
}
