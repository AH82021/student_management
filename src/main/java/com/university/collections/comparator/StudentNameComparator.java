package com.university.collections.comparator;

import com.university.collections.model.Student;
import java.util.Comparator;

/**
 * ============================================================================
 * COMPARATOR SKELETON: StudentNameComparator
 * ============================================================================
 * LEARNING OBJECTIVE:
 * Learn how to define custom ordering for objects using `java.util.Comparator<T>`.
 * 
 * INSTRUCTIONS FOR STUDENT:
 * 1. Implement the `compare(Student s1, Student s2)` method.
 * 2. Order students alphabetically by name in ascending order (A to Z).
 * 3. HINT: String implements `Comparable<String>`, so you can use `s1.getName().compareTo(s2.getName())`
 *    or `String.CASE_INSENSITIVE_ORDER`.
 */
public class StudentNameComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        // TODO [COMPARATOR 1]: Implement alphabetical comparison by name.
        // Rules:
        // - Return negative int if s1.getName() comes before s2.getName()
        // - Return 0 if both names are identical
        // - Return positive int if s1.getName() comes after s2.getName()
        //
        // Your code here:
        int result = s1.getName().compareTo(s2.getName());
        if (result < 0) return -1;
        if (result > 0) return 1;
        return 0;
    }
}
