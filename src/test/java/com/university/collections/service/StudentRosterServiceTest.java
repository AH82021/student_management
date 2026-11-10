package com.university.collections.service;

import com.university.collections.comparator.StudentGpaComparator;
import com.university.collections.comparator.StudentNameComparator;
import com.university.collections.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================================
 * UNIT TEST SUITE: StudentRosterServiceTest
 * ============================================================================
 * Students can run `mvn test` in the terminal to verify their progress!
 * Each test corresponds directly to a TODO task in `StudentRosterServiceImpl`
 * or the comparator classes.
 */
class StudentRosterServiceTest {

    private StudentRosterService service;

    @BeforeEach
    void setUp() {
        service = new StudentRosterServiceImpl();
    }

    @Test
    @DisplayName("Task 2: addStudent should append student and reject duplicates")
    void testAddStudent() {
        Student s1 = new Student(1, "Alice", 3.8);
        Student duplicate = new Student(1, "Alice Clone", 3.9);

        assertTrue(service.addStudent(s1), "Should successfully add new student");
        assertFalse(service.addStudent(duplicate), "Should reject student with duplicate ID");
        assertFalse(service.addStudent(null), "Should reject null student");
    }

    @Test
    @DisplayName("Task 3: insertStudentAt should place student at given index")
    void testInsertStudentAt() {
        service.addStudent(new Student(1, "Alice", 3.8));
        service.addStudent(new Student(3, "Charlie", 3.5));

        Student middle = new Student(2, "Bob", 3.2);
        assertTrue(service.insertStudentAt(1, middle), "Should insert at index 1");
        assertFalse(service.insertStudentAt(99, new Student(4, "Invalid", 2.0)), "Should reject out-of-bounds index");
    }

    @Test
    @DisplayName("Task 4: getStudentAt should retrieve student by valid index")
    void testGetStudentAt() {
        Student s1 = new Student(10, "Diana", 4.0);
        service.addStudent(s1);

        assertEquals(s1, service.getStudentAt(0));
        assertNull(service.getStudentAt(1), "Out of bounds index should return null");
        assertNull(service.getStudentAt(-1), "Negative index should return null");
    }

    @Test
    @DisplayName("Task 5: updateStudentAt should replace and return old element")
    void testUpdateStudentAt() {
        Student original = new Student(1, "Original", 3.0);
        Student updated = new Student(1, "Updated", 3.5);
        service.addStudent(original);

        Student old = service.updateStudentAt(0, updated);
        assertEquals(original, old, "updateStudentAt should return the replaced student");
        assertEquals("Updated", service.getStudentAt(0).getName());
    }

    @Test
    @DisplayName("Task 6: findStudentById should find student via iteration")
    void testFindStudentById() {
        Student target = new Student(42, "Zoe", 3.9);
        service.addStudent(new Student(1, "Adam", 3.1));
        service.addStudent(target);

        assertEquals(target, service.findStudentById(42));
        assertNull(service.findStudentById(999), "Unregistered ID should return null");
    }

    @Test
    @DisplayName("Task 7: containsStudent should check presence via equals()")
    void testContainsStudent() {
        service.addStudent(new Student(100, "Eve", 3.7));

        assertTrue(service.containsStudent(new Student(100, "Different Instance", 0.0)));
        assertFalse(service.containsStudent(new Student(200, "Not Present", 0.0)));
    }

    @Test
    @DisplayName("Task 8: indexOfStudent should return correct position")
    void testIndexOfStudent() {
        Student s1 = new Student(1, "A", 3.0);
        Student s2 = new Student(2, "B", 3.0);
        service.addStudent(s1);
        service.addStudent(s2);

        assertEquals(0, service.indexOfStudent(s1));
        assertEquals(1, service.indexOfStudent(s2));
        assertEquals(-1, service.indexOfStudent(new Student(99, "X", 3.0)));
    }

    @Test
    @DisplayName("Task 9 & 10: removeStudentAt and removeStudent")
    void testRemovals() {
        Student s1 = new Student(1, "First", 3.0);
        Student s2 = new Student(2, "Second", 3.0);
        service.addStudent(s1);
        service.addStudent(s2);

        assertEquals(s1, service.removeStudentAt(0), "removeStudentAt should return removed student");
        assertTrue(service.removeStudent(s2), "removeStudent(Object) should return true");
        assertFalse(service.removeStudent(s2), "Removing already removed student should return false");
    }

    @Test
    @DisplayName("Task 11: removeStudentsWithGpaBelow safely removes using Iterator")
    void testRemoveStudentsWithGpaBelow() {
        service.addStudent(new Student(1, "Low 1", 1.8));
        service.addStudent(new Student(2, "High", 3.9));
        service.addStudent(new Student(3, "Low 2", 2.2));

        int removed = service.removeStudentsWithGpaBelow(2.5);
        assertEquals(2, removed, "Should have removed 2 students below GPA 2.5");
        assertEquals(1, service.getSize());
        assertEquals("High", service.getStudentAt(0).getName());
    }

    @Test
    @DisplayName("Task 12: addAllStudents should append entire collection")
    void testAddAllStudents() {
        List<Student> batch = Arrays.asList(
                new Student(1, "One", 3.0),
                new Student(2, "Two", 3.5)
        );
        service.addAllStudents(batch);
        assertEquals(2, service.getSize());
    }

    @Test
    @DisplayName("Task 13: toArrayCopy should return native array")
    void testToArrayCopy() {
        service.addStudent(new Student(1, "One", 3.0));
        service.addStudent(new Student(2, "Two", 3.5));

        Student[] arr = service.toArrayCopy();
        assertNotNull(arr);
        assertEquals(2, arr.length);
        assertEquals("One", arr[0].getName());
    }

    @Test
    @DisplayName("Task 14: sortByName with StudentNameComparator")
    void testSortByName() {
        service.addStudent(new Student(1, "Zack", 3.0));
        service.addStudent(new Student(2, "Alice", 3.5));
        service.addStudent(new Student(3, "Bob", 3.2));

        service.sortByName();
        assertEquals("Alice", service.getStudentAt(0).getName());
        assertEquals("Bob", service.getStudentAt(1).getName());
        assertEquals("Zack", service.getStudentAt(2).getName());
    }

    @Test
    @DisplayName("Task 15: sortByGpaDescending with StudentGpaComparator")
    void testSortByGpaDescending() {
        service.addStudent(new Student(1, "Mid", 3.0));
        service.addStudent(new Student(2, "High", 3.9));
        service.addStudent(new Student(3, "Low", 2.1));

        service.sortByGpaDescending();
        assertEquals("High", service.getStudentAt(0).getName());
        assertEquals("Mid", service.getStudentAt(1).getName());
        assertEquals("Low", service.getStudentAt(2).getName());
    }

    @Test
    @DisplayName("Task 17: enrollCourse adds course to student's inner list")
    void testEnrollCourse() {
        service.addStudent(new Student(10, "Student", 3.5));

        assertTrue(service.enrollCourse(10, "CS101"));
        assertFalse(service.enrollCourse(10, "CS101"), "Duplicate course enrollment should return false");
        assertFalse(service.enrollCourse(99, "CS101"), "Non-existent student should return false");
    }

    @Test
    @DisplayName("Comparators: Direct comparison checks")
    void testComparatorsDirectly() {
        Student a = new Student(1, "Amy", 3.9);
        Student b = new Student(2, "Brian", 3.2);

        StudentNameComparator nameComp = new StudentNameComparator();
        assertTrue(nameComp.compare(a, b) < 0, "Amy should precede Brian");

        StudentGpaComparator gpaComp = new StudentGpaComparator();
        assertTrue(gpaComp.compare(a, b) < 0, "Higher GPA (3.9) should precede lower GPA (3.2) in descending order");
    }
}
