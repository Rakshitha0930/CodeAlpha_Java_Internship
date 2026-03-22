package com.grade.tracker;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a student with their details and subject marks.
 * Implements Serializable for file handling and Comparable for sorting by total marks.
 */
public class Student implements Serializable, Comparable<Student> {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private Map<String, Integer> subjectsMarks;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.subjectsMarks = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, Integer> getSubjectsMarks() {
        return subjectsMarks;
    }

    public void addSubjectMark(String subject, int mark) {
        if (mark >= 0 && mark <= 100) {
            this.subjectsMarks.put(subject, mark);
        } else {
            System.out.println("Invalid marks. Must be between 0 and 100.");
        }
    }

    public void removeSubject(String subject) {
        this.subjectsMarks.remove(subject);
    }

    public int getTotalMarks() {
        int total = 0;
        for (int mark : subjectsMarks.values()) {
            total += mark;
        }
        return total;
    }

    public double getAverageMark() {
        if (subjectsMarks.isEmpty()) return 0.0;
        return (double) getTotalMarks() / subjectsMarks.size();
    }

    public String getGrade() {
        double avg = getAverageMark();
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }

    @Override
    public int compareTo(Student other) {
        // Sort descending by total marks
        return Integer.compare(other.getTotalMarks(), this.getTotalMarks());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("ID: %-10s | Name: %-20s | Total: %-5d | Avg: %-6.2f | Grade: %-2s\n", 
            id, name, getTotalMarks(), getAverageMark(), getGrade()));
        sb.append("   Subjects: ");
        if (subjectsMarks.isEmpty()) {
            sb.append("No subjects added.");
        } else {
            for (Map.Entry<String, Integer> entry : subjectsMarks.entrySet()) {
                sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("  ");
            }
        }
        return sb.toString();
    }
}
