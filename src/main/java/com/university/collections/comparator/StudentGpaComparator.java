package com.university.collections.comparator;

import com.university.collections.model.Student;
import java.util.Comparator;

/**
 * ============================================================================
 * COMPARATOR SKELETON: StudentGpaComparator
 * ============================================================================
 * LEARNING OBJECTIVE:
 * Learn how to sort floating-point numbers in descending order (highest GPA first).
 * 
 * INSTRUCTIONS FOR STUDENT:
 * 1. Implement the `compare(Student s1, Student s2)` method.
 * 2. Order students so higher GPAs come before lower GPAs (Descending).
 * 3. HINT: `Double.compare(d1, d2)` compares ascending. To get descending order,
 *    either compare `Double.compare(s2.getGpa(), s1.getGpa())` or negate the ascending result.
 */
public class StudentGpaComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        // TODO [COMPARATOR 2]: Implement descending comparison by GPA.
        // Rules:
        // - Return negative int if s1 has HIGHER GPA than s2 (s1 comes first)
        // - Return 0 if both have the same GPA
        // - Return positive int if s1 has LOWER GPA than s2 (s2 comes first)
        //
        // Your code here:
        if (s1.getGpa() > s2.getGpa()) return -1;
        if (s1.getGpa() < s2.getGpa()) return 1;

        return 0;
    }
}
