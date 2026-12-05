package com.university.collections.service;

import com.university.collections.comparator.StudentGpaComparator;
import com.university.collections.comparator.StudentNameComparator;
import com.university.collections.model.Student;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/**
 * ============================================================================
 * SERVICE IMPLEMENTATION SKELETON: StudentRosterServiceImpl
 * ============================================================================
 * <p>
 * WELCOME STUDENT!
 * Your mission is to implement all TODO tasks in this class using the Java
 * Collections Framework (specifically Collection, List, and ArrayList).
 * <p>
 * GUIDELINES:
 * 1. Read the instructions for each `// TODO [TASK #]` carefully.
 * 2. Observe the difference between methods provided by `Collection` vs `List`.
 * 3. Replace the placeholder return statements with your logic.
 * 4. Run `mvn test` to verify your implementations with unit tests.
 * 5. Run `mvn exec:java` to test interactively through the console menu.
 */
public class StudentRosterServiceImpl implements StudentRosterService {

    /**
     * CORE FIELD: The student roster.
     * Note: Declared as `List<Student>` (interface), instantiated as `ArrayList<Student>`.
     */
    private final List<Student> roster;

    public StudentRosterServiceImpl() {
        // TODO [TASK 1]: INITIALIZE THE ROSTER LIST
        // Instruction:
        // Instantiate the `roster` field as an empty `ArrayList<Student>`.
        // Example: this.roster = new ArrayList<>();
        this.roster = new ArrayList<>();
    }

    /**
     * TASK 2: ADD TO END OF LIST (Collection.add)
     * <p>
     * Instructions:
     * - A student must NOT be null. If student is null, return false.
     * - Check if a student with the same ID already exists in `roster`.
     * If a duplicate ID exists, do not add and return false.
     * - Append the student to the end of the `roster` list using `roster.add(student)`.
     * - Return true upon successful addition.
     * <p>
     * Related API: `List.add(E e)` (inherited from Collection)
     */
    @Override
    public boolean addStudent(Student student) {
        // TODO [TASK 2]: Student implementation here
        if (student == null) {
            return false;
        }
        for (Student s : roster) {
            if (s.getId() == student.getId()) {
                return false;
            }
        }
        roster.add(student);
        return true;
    }

    /**
     * TASK 3: INSERT AT SPECIFIC POSITION (List.add with index)
     * <p>
     * Instructions:
     * - A student must NOT be null. If student is null, return false.
     * - Check if `index` is within valid insertion bounds:
     * Valid range is: 0 <= index <= roster.size().
     * If index is invalid, return false.
     * - Verify no student with the same ID already exists; if duplicate exists, return false.
     * - Insert the student at the given index: `roster.add(index, student)`.
     * - Return true.
     * <p>
     * Key Takeaway:
     * Unlike generic Collections, a `List` maintains an ordered sequence with index-based insertion.
     * <p>
     * Related API: `List.add(int index, E element)`
     */
    @Override
    public boolean insertStudentAt(int index, Student student) {
        // TODO [TASK 3]: Student implementation here
        if (student == null) {
            return false;
        }
        if (index < 0 || index > roster.size()) {
            return false;
        }
        for (Student s : roster) {
            if (s.getId() == student.getId()) {
                return false;
            }
        }
        roster.add(index, student);
        return true;
    }

    /**
     * TASK 4: RETRIEVE BY INDEX (List.get)
     * <p>
     * Instructions:
     * - Validate index: must be >= 0 and < roster.size().
     * - If index is out of bounds, return null.
     * - Return the student at the specified position using `roster.get(index)`.
     * <p>
     * Related API: `List.get(int index)`
     */
    @Override
    public Student getStudentAt(int index) {
        // TODO [TASK 4]: Student implementation here
        if (index < 0 || index >= roster.size()) {
            return null;
        }
        return roster.get(index);
    }

    /**
     * TASK 5: UPDATE ELEMENT AT INDEX (List.set)
     * <p>
     * Instructions:
     * - Validate index: must be >= 0 and < roster.size().
     * - If index is invalid or `updatedStudent` is null, return null.
     * - Replace the student at `index` using `roster.set(index, updatedStudent)`.
     * - Return the previous student that was replaced.
     * <p>
     * Related API: `List.set(int index, E element)`
     */
    @Override
    public Student updateStudentAt(int index, Student updatedStudent) {
        // TODO [TASK 5]: Student implementation here
        if (updatedStudent == null) {
            return null;
        }
        if (index < 0 || index >= roster.size()) {
            return null;
        }
        return roster.set(index, updatedStudent);
    }


    /**
     * TASK 6: SEARCH BY ID USING ITERATION (Enhanced For-Each Loop)
     * <p>
     * Instructions:
     * - Traverse the `roster` using an enhanced for-loop (`for (Student s : roster)`).
     * - If `s.getId() == id`, return `s`.
     * - If the loop finishes without finding a match, return null.
     * <p>
     * Key Takeaway:
     * The enhanced for-loop works on any class implementing `java.lang.Iterable`,
     * which is the super-interface of `Collection`.
     */
    @Override
    public Student findStudentById(int id) {
        // TODO [TASK 6]: Student implementation here
        for (Student s : roster) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    /**
     * TASK 7: CHECK EXISTENCE (Collection.contains)
     * <p>
     * Instructions:
     * - If `student` is null, return false.
     * - Check if `roster` contains `student` using `roster.contains(student)`.
     * - Return true if found, false otherwise.
     * <p>
     * Key Takeaway:
     * `contains` delegates to `Student.equals(Object o)`. Because Student overrides equals
     * by ID, `contains` accurately finds matches even if the objects are distinct instances!
     * <p>
     * Related API: `Collection.contains(Object o)`
     */
    @Override
    public boolean containsStudent(Student student) {
        // TODO [TASK 7]: Student implementation here
        if (student == null) {
            return false;
        }
        return roster.contains(student);
    }

    /**
     * TASK 8: LOCATE INDEX (List.indexOf)
     * <p>
     * Instructions:
     * - Find and return the zero-based index of the first occurrence of `student`.
     * - If not present or student is null, return -1.
     * <p>
     * Related API: `List.indexOf(Object o)`
     */
    @Override
    public int indexOfStudent(Student student) {
        // TODO [TASK 8]: Student implementation here
        if (student == null) {
            return -1;
        }
        return roster.indexOf(student);
    }

    /**
     * TASK 9: REMOVE BY INDEX (List.remove(int index))
     * <p>
     * Instructions:
     * - Check bounds: index >= 0 and index < roster.size().
     * - If index is invalid, return null.
     * - Remove and return the student at `index` using `roster.remove(index)`.
     * <p>
     * Watch Out:
     * List has TWO overloaded remove methods:
     * 1. `remove(int index)` -> removes by position and returns removed element E.
     * 2. `remove(Object o)` -> removes first matching element and returns boolean.
     * Be sure you understand which one you are calling!
     */
    @Override
    public Student removeStudentAt(int index) {
        // TODO [TASK 9]: Student implementation here
        if (index < 0 || index >= roster.size()) {
            return null;
        }
        return roster.remove(index);
    }

    /**
     * TASK 10: REMOVE BY OBJECT (Collection.remove(Object o))
     * <p>
     * Instructions:
     * - If student is null, return false.
     * - Remove the student using `roster.remove(student)`.
     * - Return true if an element was removed, false otherwise.
     * <p>
     * Related API: `Collection.remove(Object o)`
     */
    @Override
    public boolean removeStudent(Student student) {
        // TODO [TASK 10]: Student implementation here
        if (student == null) {
            return false;
        }
        return roster.remove(student);
    }

    /**
     * TASK 11: SAFE REMOVAL DURING TRAVERSAL (Iterator & ConcurrentModificationException)
     * <p>
     * PROBLEM STATEMENT:
     * Remove all students from `roster` whose GPA is strictly below `cutoffGpa`.
     * Return the count of removed students.
     * <p>
     * CRITICAL JAVA LESSON:
     * If you try to remove elements inside an enhanced for-each loop:
     * for (Student s : roster) {
     * if (s.getGpa() < cutoffGpa) roster.remove(s); // CRASH!
     * }
     * Java throws a `java.util.ConcurrentModificationException`!
     * <p>
     * The correct way to remove elements while iterating:
     * Use `Iterator<Student>`:
     * Iterator<Student> it = roster.iterator();
     * while (it.hasNext()) {
     * Student s = it.next();
     * if (s.getGpa() < cutoffGpa) {
     * it.remove(); // Safe removal!
     * count++;
     * }
     * }
     * <p>
     * Instructions:
     * - Implement the Iterator-based removal as described above.
     * - Track and return how many students were removed.
     */
    @Override
    public int removeStudentsWithGpaBelow(double cutoffGpa) {
        // TODO [TASK 11]: Student implementation here
        int count = 0;
        Iterator<Student> it = roster.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.getGpa() < cutoffGpa) {
                it.remove();
                count++;
            }
        }
        return count;
    }

    /**
     * TASK 12: BULK ADDITION (Collection.addAll)
     * <p>
     * Instructions:
     * - If `newStudents` is null or empty, do nothing.
     * - Add all elements of `newStudents` into `roster` using `roster.addAll(newStudents)`.
     * <p>
     * Related API: `Collection.addAll(Collection<? extends E> c)`
     */
    @Override
    public void addAllStudents(Collection<Student> newStudents) {
        // TODO [TASK 12]: Student implementation here
        if (newStudents == null || newStudents.isEmpty()) {
            return;
        }
        roster.addAll(newStudents);
    }

    /**
     * TASK 13: CONVERT COLLECTION TO ARRAY (Collection.toArray)
     * <p>
     * Instructions:
     * - Convert `roster` to a native typed array `Student[]`.
     * - HINT: Use `roster.toArray(new Student[0])`.
     * - Return the array.
     * <p>
     * Related API: `<T> T[] Collection.toArray(T[] a)`
     */
    @Override
    public Student[] toArrayCopy() {
        // TODO [TASK 13]: Student implementation here
        return roster.toArray(new Student[0]);
    }

    /**
     * TASK 14: SORTING BY NAME (Collections.sort with Custom Comparator)
     * <p>
     * Instructions:
     * - Instantiate `StudentNameComparator`.
     * - Sort `roster` using either:
     * `Collections.sort(roster, new StudentNameComparator());`
     * OR:
     * `roster.sort(new StudentNameComparator());`
     * <p>
     * Note: Make sure you also implemented the comparator in `StudentNameComparator.java`!
     */
    @Override
    public void sortByName() {
        // TODO [TASK 14]: Student implementation here
        roster.sort(new StudentNameComparator());
    }

    /**
     * TASK 15: SORTING BY GPA DESCENDING (Collections.sort with Custom Comparator)
     * <p>
     * Instructions:
     * - Instantiate `StudentGpaComparator`.
     * - Sort `roster` using `roster.sort(new StudentGpaComparator());`.
     * <p>
     * Note: Make sure you also implemented the comparator in `StudentGpaComparator.java`!
     */
    @Override
    public void sortByGpaDescending() {
        // TODO [TASK 15]: Student implementation here
        roster.sort(new StudentGpaComparator());
    }

    /**
     * TASK 16: SORTING BY ID ASCENDING (Using Comparator.comparingInt or Lambda)
     * <p>
     * Instructions:
     * - Sort `roster` by Student ID in ascending order (lowest to highest).
     * - HINT: You can use `Comparator.comparingInt(Student::getId)`:
     * `roster.sort(Comparator.comparingInt(Student::getId));`
     */
    @Override
    public void sortByIdAscending() {
        // TODO [TASK 16]: Student implementation here
        roster.sort(Comparator.comparingInt(Student::getId));    }

    /**
     * TASK 17: NESTED COLLECTION OPERATIONS (Working with Student's Course List)
     * <p>
     * Instructions:
     * - Find the student with ID `studentId`. If not found, return false.
     * - If `courseName` is null or empty, return false.
     * - Retrieve their course list: `List<String> courses = student.getEnrolledCourses();`
     * - Check if `courses.contains(courseName)`.
     * - If not already present, add `courseName` to `courses` and return true; else return false.
     */
    @Override
    public boolean enrollCourse(int studentId, String courseName) {
        // TODO [TASK 17]: Student implementation here
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }
        if (courseName == null || courseName.isEmpty()) {
            return false;
        }
        List<String> courses = student.getEnrolledCourses();
        if (courses.contains(courseName)) {
            return false;
        }
        courses.add(courseName);
        return true;
    }

    /**
     * TASK 18: COLLECTION SIZING AND STATE (size, isEmpty, clear)
     */
    @Override
    public int getSize() {
        // TODO [TASK 18.A]: Return the number of elements using roster.size()
        return roster.size();
    }

    @Override
    public boolean isEmpty() {
        // TODO [TASK 18.B]: Return true if roster has no elements using roster.isEmpty()
        return roster.isEmpty();
    }

    @Override
    public void clearRoster() {
        // TODO [TASK 18.C]: Remove all elements from roster using roster.clear()
        roster.clear();
    }

    @Override
    public List<Student> getAllStudents() {
        // Returns an unmodifiable view to protect internal list encapsulation
        return Collections.unmodifiableList(roster);
    }
}
