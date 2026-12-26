import java.util.*;
import java.util.stream.*;

class Student
{
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks)
    {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString()
    {
        return "ID: " + id + ", Name: " + name +
               ", Marks: " + marks;
    }
}

class StudentStreamDemo
{
    public static void main(String[] args)
    {
        List<Student> students = Arrays.asList(
            new Student(1, "Ramu", 85),
            new Student(2, "Rahul", 45),
            new Student(3, "Priya", 75),
            new Student(4, "Kiran", 55),
            new Student(5, "Sneha", 90),
            new Student(6, "Arun", 60)
        );

        // Display students who scored 60 or more marks
        System.out.println("Students who scored 60 or more marks:");

        students.stream()
                .filter(s -> s.marks >= 60)
                .forEach(System.out::println);

        // Calculate average marks of all students
        double avgMarks = students.stream()
                                  .mapToDouble(s -> s.marks)
                                  .average()
                                  .orElse(0.0);

        System.out.println("\nAverage Marks: " + avgMarks);
    }
}