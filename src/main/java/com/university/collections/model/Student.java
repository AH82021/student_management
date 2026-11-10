package com.university.collections.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * ============================================================================
 * MODEL CLASS: Student
 * ============================================================================
 * Represents a student record in the university database.
 * 
 * Notice how `enrolledCourses` is declared as the interface `List<String>`
 * rather than the concrete class `ArrayList<String>`.
 * 
 * KEY LEARNING CONCEPT - EQUALS & HASHCODE:
 * Methods like `List.contains(Object o)`, `List.indexOf(Object o)`, and
 * `List.remove(Object o)` rely internally on the element's `.equals(Object)` method!
 * In this class, two Student objects are considered equal if they share the same `id`.
 */
public class Student {
    private final int id;
    private String name;
    private double gpa;
    private final List<String> enrolledCourses;

    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
        // Instantiating concrete ArrayList, stored in List interface reference
        this.enrolledCourses = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public List<String> getEnrolledCourses() {
        return enrolledCourses;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("[ID: %03d | Name: %-15s | GPA: %.2f | Courses: %s]",
                id, name, gpa, enrolledCourses.isEmpty() ? "None" : enrolledCourses.toString());
    }
}
