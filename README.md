# Java Collections Framework Lab: Collection, List & ArrayList

A hands-on Maven-based Java console application designed for students to master the Java Collections Framework.

---

## 🎯 Learning Objectives

1. **Hierarchy & Design Principles**:
   - `Collection` (interface) $\rightarrow$ `List` (interface) $\rightarrow$ `ArrayList` (class).
   - "Program to an interface, not an implementation" (`List<Student> list = new ArrayList<>()`).
2. **Collection vs. List Operations**:
   - Generic collection methods: `add`, `remove(Object)`, `contains`, `size`, `isEmpty`, `clear`, `addAll`, `toArray`.
   - List positional index methods: `get(index)`, `set(index, element)`, `add(index, element)`, `remove(index)`, `indexOf(element)`.
3. **Safe Traversal & Deletion**:
   - Why removing elements in a standard `for-each` loop throws `ConcurrentModificationException`.
   - How to use `Iterator<T>` and `iterator.remove()` safely.
4. **Custom Sorting & Comparators**:
   - Implementing `java.util.Comparator<T>` for custom sorting logic.
   - Sorting alphabetically and numerically (ascending/descending).
5. **Inner Collections**:
   - Working with nested lists (`List<String>` for courses inside `Student`).

---

## 📂 Project Structure

```
student-collections-lab/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── university/
    │               └── collections/
    │                   ├── App.java                               # Interactive Console UI
    │                   ├── model/
    │                   │   └── Student.java                       # Data Model
    │                   ├── comparator/
    │                   │   ├── StudentNameComparator.java         # [TODO] Sort by name
    │                   │   └── StudentGpaComparator.java          # [TODO] Sort by GPA descending
    │                   └── service/
    │                       ├── StudentRosterService.java          # Service interface
    │                       └── StudentRosterServiceImpl.java      # [TODO] Core skeleton to complete
    └── test/
        └── java/
            └── com/
                └── university/
                    └── collections/
                        └── service/
                            └── StudentRosterServiceTest.java      # JUnit 5 test suite
```

---

## 🚀 Getting Started

### 1. Compile the Project
From the `student-collections-lab` directory:
```bash
mvn compile
```

### 2. Run the Interactive Console Application
```bash
mvn exec:java
```

### 3. Run the Unit Test Suite
Verify your progress and test implementations:
```bash
mvn test
```

---

## 📝 Student Workflow

1. Open `src/main/java/com/university/collections/service/StudentRosterServiceImpl.java`.
2. Find `// TODO [TASK #]` comments.
3. Read the instructions, method descriptions, and hints in the comments.
4. Replace placeholder return values with your logic.
5. Complete `StudentNameComparator.java` and `StudentGpaComparator.java`.
6. Run `mvn test` until all tests pass!
