package com.university.collections;

import com.university.collections.model.Student;
import com.university.collections.service.StudentRosterService;
import com.university.collections.service.StudentRosterServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * ============================================================================
 * CONSOLE ENTRYPOINT: App
 * ============================================================================
 * An interactive console application for students to test their Collections
 * implementations manually while building out the service layer.
 */
public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentRosterService service = new StudentRosterServiceImpl();

        System.out.println("==================================================================");
        System.out.println("   STUDENT COLLECTIONS LAB: Collection, List & ArrayList");
        System.out.println("==================================================================");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Select an option (0-14): ");
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> handleAddStudent(scanner, service);
                    case "2" -> handleInsertAtIndex(scanner, service);
                    case "3" -> handleViewAll(service);
                    case "4" -> handleGetByIndex(scanner, service);
                    case "5" -> handleUpdateByIndex(scanner, service);
                    case "6" -> handleFindById(scanner, service);
                    case "7" -> handleContainsCheck(scanner, service);
                    case "8" -> handleRemoveByIndex(scanner, service);
                    case "9" -> handleRemoveLowGpa(scanner, service);
                    case "10" -> handleSortMenu(scanner, service);
                    case "11" -> handleEnrollCourse(scanner, service);
                    case "12" -> handleBulkLoadSample(service);
                    case "13" -> handleExportToArray(service);
                    case "14" -> handleClearAll(service);
                    case "0" -> {
                        System.out.println("\nExiting lab. Keep mastering Java Collections!");
                        running = false;
                    }
                    default -> System.out.println(">> Invalid choice! Please enter a number between 0 and 14.");
                }
            } catch (Exception e) {
                System.out.println(">> Error processing request: " + e.getMessage());
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println(" 1. [Collection.add] Add Student to end of roster");
        System.out.println(" 2. [List.add(index, e)] Insert Student at specific index");
        System.out.println(" 3. [Traversal / forEach] View all students");
        System.out.println(" 4. [List.get] Retrieve Student by index");
        System.out.println(" 5. [List.set] Update Student at index");
        System.out.println(" 6. [Linear Search / for-each] Find Student by ID");
        System.out.println(" 7. [Collection.contains] Check if Student exists");
        System.out.println(" 8. [List.remove(index)] Remove Student by index");
        System.out.println(" 9. [Iterator.remove] Filter/Remove students below GPA");
        System.out.println("10. [Collections.sort] Sort roster (by Name, GPA, or ID)");
        System.out.println("11. [Sub-List] Enroll a Student in a Course");
        System.out.println("12. [Collection.addAll] Load sample batch of students");
        System.out.println("13. [Collection.toArray] Export roster to native array");
        System.out.println("14. [Collection.clear] Clear entire roster");
        System.out.println(" 0. Exit");
    }

    private static void handleAddStudent(Scanner scanner, StudentRosterService service) {
        System.out.print("Enter Student ID (int): ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Student GPA (0.0 - 4.0): ");
        double gpa = Double.parseDouble(scanner.nextLine().trim());

        boolean ok = service.addStudent(new Student(id, name, gpa));
        if (ok) {
            System.out.println(">> SUCCESS: Student added to roster.");
        } else {
            System.out.println(">> FAILED: Could not add student (duplicate ID or method not yet implemented).");
        }
    }

    private static void handleInsertAtIndex(Scanner scanner, StudentRosterService service) {
        System.out.print("Enter Index position to insert at: ");
        int index = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter Student ID (int): ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Student GPA (0.0 - 4.0): ");
        double gpa = Double.parseDouble(scanner.nextLine().trim());

        boolean ok = service.insertStudentAt(index, new Student(id, name, gpa));
        if (ok) {
            System.out.println(">> SUCCESS: Student inserted at index " + index);
        } else {
            System.out.println(">> FAILED: Invalid index or duplicate ID (or method not yet implemented).");
        }
    }

    private static void handleViewAll(StudentRosterService service) {
        if (service.isEmpty() || service.getAllStudents().isEmpty()) {
            System.out.println(">> The roster is currently empty (or isEmpty() needs implementation).");
            return;
        }
        System.out.println("\n--- Current Roster (Total: " + service.getSize() + ") ---");
        List<Student> students = service.getAllStudents();
        for (int i = 0; i < students.size(); i++) {
            System.out.printf("Index [%d] -> %s%n", i, students.get(i));
        }
    }

    private static void handleGetByIndex(Scanner scanner, StudentRosterService service) {
        System.out.print("Enter index to retrieve: ");
        int index = Integer.parseInt(scanner.nextLine().trim());
        Student s = service.getStudentAt(index);
        if (s != null) {
            System.out.println(">> Found at index " + index + ": " + s);
        } else {
            System.out.println(">> No student found at index " + index + " (out of bounds or not implemented).");
        }
    }

    private static void handleUpdateByIndex(Scanner scanner, StudentRosterService service) {
        System.out.print("Enter index to update: ");
        int index = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter New Student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter New Student Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter New Student GPA: ");
        double gpa = Double.parseDouble(scanner.nextLine().trim());

        Student replaced = service.updateStudentAt(index, new Student(id, name, gpa));
        if (replaced != null) {
            System.out.println(">> Replaced old student: " + replaced);
            System.out.println(">> Successfully updated element at index " + index);
        } else {
            System.out.println(">> Update failed (invalid index or not implemented).");
        }
    }

    private static void handleFindById(Scanner scanner, StudentRosterService service) {
        System.out.print("Enter Student ID to find: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Student s = service.findStudentById(id);
        if (s != null) {
            System.out.println(">> Student Found: " + s);
        } else {
            System.out.println(">> Student with ID " + id + " not found (or not implemented).");
        }
    }

    private static void handleContainsCheck(Scanner scanner, StudentRosterService service) {
        System.out.print("Enter Student ID to check existence: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Student dummy = new Student(id, "dummy", 0.0);
        boolean exists = service.containsStudent(dummy);
        System.out.println(">> Does student with ID " + id + " exist in roster? " + exists);
    }

    private static void handleRemoveByIndex(Scanner scanner, StudentRosterService service) {
        System.out.print("Enter index to remove: ");
        int index = Integer.parseInt(scanner.nextLine().trim());
        Student removed = service.removeStudentAt(index);
        if (removed != null) {
            System.out.println(">> Successfully removed: " + removed);
        } else {
            System.out.println(">> Removal failed (index invalid or not implemented).");
        }
    }

    private static void handleRemoveLowGpa(Scanner scanner, StudentRosterService service) {
        System.out.print("Enter cutoff GPA (students BELOW this will be safely removed): ");
        double cutoff = Double.parseDouble(scanner.nextLine().trim());
        int removedCount = service.removeStudentsWithGpaBelow(cutoff);
        System.out.println(">> Removed " + removedCount + " student(s) using Iterator.");
    }

    private static void handleSortMenu(Scanner scanner, StudentRosterService service) {
        System.out.println("Select Sorting Criteria:");
        System.out.println("  1. By Name alphabetically (A to Z)");
        System.out.println("  2. By GPA descending (Top performers first)");
        System.out.println("  3. By ID ascending");
        System.out.print("Choice (1-3): ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> {
                service.sortByName();
                System.out.println(">> Sorted by Name. Use option 3 to view roster.");
            }
            case "2" -> {
                service.sortByGpaDescending();
                System.out.println(">> Sorted by GPA descending. Use option 3 to view roster.");
            }
            case "3" -> {
                service.sortByIdAscending();
                System.out.println(">> Sorted by ID ascending. Use option 3 to view roster.");
            }
            default -> System.out.println(">> Invalid sorting option.");
        }
    }

    private static void handleEnrollCourse(Scanner scanner, StudentRosterService service) {
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter Course Code (e.g. CS101, MATH200): ");
        String course = scanner.nextLine().trim();

        boolean ok = service.enrollCourse(id, course);
        if (ok) {
            System.out.println(">> SUCCESS: Course '" + course + "' enrolled for Student ID " + id);
        } else {
            System.out.println(">> FAILED: Student not found, course already enrolled, or not implemented.");
        }
    }

    private static void handleBulkLoadSample(StudentRosterService service) {
        List<Student> sampleData = Arrays.asList(
                new Student(101, "Alice Smith", 3.85),
                new Student(102, "Bob Johnson", 2.70),
                new Student(103, "Charlie Brown", 3.20),
                new Student(104, "Diana Prince", 3.95),
                new Student(105, "Evan Wright", 2.45)
        );
        service.addAllStudents(sampleData);
        System.out.println(">> Sample batch of " + sampleData.size() + " students added via addAllStudents().");
    }

    private static void handleExportToArray(StudentRosterService service) {
        Student[] arr = service.toArrayCopy();
        System.out.println(">> Native array exported. Total length: " + arr.length);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("   Array[" + i + "] = " + arr[i]);
        }
    }

    private static void handleClearAll(StudentRosterService service) {
        service.clearRoster();
        System.out.println(">> Roster cleared via clearRoster().");
        System.out.println("demo for pushing the project");
    }
}
