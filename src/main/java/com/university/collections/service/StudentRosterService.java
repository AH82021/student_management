package com.university.collections.service;

import com.university.collections.model.Student;
import java.util.Collection;
import java.util.List;

/**
 * ============================================================================
 * SERVICE INTERFACE: StudentRosterService
 * ============================================================================
 * Defines the contract for managing a collection of students.
 * Notice that public methods accept and return `Collection` or `List` interfaces,
 * hiding the underlying data structure (ArrayList) from callers.
 */
public interface StudentRosterService {

    // --- Basic Operations ---
    boolean addStudent(Student student);
    boolean insertStudentAt(int index, Student student);
    Student getStudentAt(int index);
    Student updateStudentAt(int index, Student updatedStudent);

    // --- Search & Inspection ---
    Student findStudentById(int id);
    boolean containsStudent(Student student);
    int indexOfStudent(Student student);
    int getSize();
    boolean isEmpty();

    // --- Deletion ---
    Student removeStudentAt(int index);
    boolean removeStudent(Student student);
    int removeStudentsWithGpaBelow(double cutoffGpa);

    // --- Bulk & Array Operations ---
    void addAllStudents(Collection<Student> newStudents);
    Student[] toArrayCopy();
    void clearRoster();

    // --- Sorting ---
    void sortByName();
    void sortByGpaDescending();
    void sortByIdAscending();

    // --- Sub-List / Nested Collections ---
    boolean enrollCourse(int studentId, String courseName);

    // --- View ---
    List<Student> getAllStudents();
}
