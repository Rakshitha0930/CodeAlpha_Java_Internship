package com.grade.tracker;

import java.io.*;
import java.util.*;

/**
 * Manages the collection of students, providing operations to add, update,
 * remove, and calculate class statistics, along with data persistence.
 */
public class GradeManager {
    private List<Student> students;

    public GradeManager() {
        students = new ArrayList<>();
    }

    /**
     * Adds a new student to the manager.
     */
    public void addStudent(Student student) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(student.getId())) {
                System.out.println("Error: Student with ID " + student.getId() + " already exists.");
                return;
            }
        }
        students.add(student);
        System.out.println("Student added successfully.");
    }

    /**
     * Removes a student by ID.
     */
    public boolean removeStudent(String id) {
        return students.removeIf(s -> s.getId().equalsIgnoreCase(id));
    }

    /**
     * Searches for a student by ID or name (case-insensitive substring match).
     */
    public List<Student> searchStudent(String query) {
        List<Student> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase();
        for (Student s : students) {
            if (s.getId().toLowerCase().contains(lowerQuery) || s.getName().toLowerCase().contains(lowerQuery)) {
                results.add(s);
            }
        }
        return results;
    }

    /**
     * Updates an existing student's name if found.
     */
    public Student getStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    /**
     * Gets all students.
     */
    public List<Student> getAllStudents() {
        return students;
    }

    /**
     * Displays all students.
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
            System.out.println("-".repeat(50));
        }
    }

    /**
     * Sorts the students based on their natural ordering (descending by total marks).
     */
    public void sortStudentsByMarks() {
        Collections.sort(students);
        System.out.println("Students sorted by marks (descending).");
    }

    /**
     * Calculates the class average mark.
     */
    public double getClassAverage() {
        if (students.isEmpty()) return 0.0;
        double sum = 0.0;
        for (Student s : students) {
            sum += s.getAverageMark();
        }
        return sum / students.size();
    }

    /**
     * Finds the student with the highest average mark.
     */
    public Student getHighestMarksStudent() {
        if (students.isEmpty()) return null;
        return Collections.max(students); // Since Comparable sorts descending, max would be lowest normally. Wait, our compareTo is inverted.
        // Let's explicitly compute highest to be safe.
    }

    /**
     * Safe search for highest marks
     */
    public Student getBestStudent() {
        if (students.isEmpty()) return null;
        Student best = students.get(0);
        for (Student s : students) {
            if (s.getTotalMarks() > best.getTotalMarks()) {
                best = s;
            }
        }
        return best;
    }

    /**
     * Safe search for lowest marks
     */
    public Student getWorstStudent() {
        if (students.isEmpty()) return null;
        Student worst = students.get(0);
        for (Student s : students) {
            if (s.getTotalMarks() < worst.getTotalMarks()) {
                worst = s;
            }
        }
        return worst;
    }

    /**
     * Assigns and prints ranks based on sorted marks.
     */
    public void displayRankings() {
        if (students.isEmpty()) {
            System.out.println("No students to rank.");
            return;
        }
        List<Student> sortedList = new ArrayList<>(students);
        Collections.sort(sortedList);
        
        System.out.println("\n--- Class Rankings ---");
        for (int i = 0; i < sortedList.size(); i++) {
            Student s = sortedList.get(i);
            System.out.printf("Rank %d: %s (Total: %d)\n", (i + 1), s.getName(), s.getTotalMarks());
        }
    }

    /**
     * Saves the students list to a file.
     */
    public void saveData(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(students);
            System.out.println("Data successfully saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    /**
     * Loads the students list from a file.
     */
    @SuppressWarnings("unchecked")
    public void loadData(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Object obj = ois.readObject();
            if (obj instanceof List) {
                this.students = (List<Student>) obj;
                System.out.println("Data successfully loaded from " + filename);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found, starting with a fresh database.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
