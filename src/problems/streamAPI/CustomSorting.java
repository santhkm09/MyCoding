package problems.streamAPI;

import java.util.*;
import java.util.stream.Collectors;
// Sort a list of students first by grade, then by name.
class Student {
    private String name;
    private String grade;

    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public String getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " (" + grade + ")";
    }
}

public class CustomSorting {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Alice", "B"),
                new Student("Bob", "A"),
                new Student("Charlie", "B"),
                new Student("Dave", "A")
        );

        List<Student> sortedStudents = students.stream()
                .sorted(Comparator.comparing(Student::getGrade).thenComparing(Student::getName))
                .collect(Collectors.toList());

        sortedStudents.forEach(System.out::println);
    }
}

