import java.util.*;

record Student(int stu_id, String sname, int mrk1, int mrk2, int mrk3,
               int tot, double avg, String grade) {}

public class StudentResult {

    public static void main(String[] args) {

        List<Student> students = List.of(
            createStudent(101, "Ramu", 90, 85, 95),
            createStudent(102, "Ravi", 75, 80, 70),
            createStudent(103, "Sneha", 60, 65, 55),
            createStudent(104, "Kiran", 35, 40, 45),
            createStudent(105, "Priya", 95, 92, 98)
        );

        System.out.printf("%-8s %-12s %-6s %-6s %-6s %-6s %-8s %-6s%n",
                "Stu_ID", "SName", "Mrk1", "Mrk2", "Mrk3",
                "Total", "Average", "Grade");

        System.out.println("------------------------------------------------------------------");

        students.stream().forEach(s -> System.out.printf(
                "%-8d %-12s %-6d %-6d %-6d %-6d %-8.2f %-6s%n",
                s.stu_id(), s.sname(), s.mrk1(), s.mrk2(), s.mrk3(),
                s.tot(), s.avg(), s.grade()
        ));
    }

    static Student createStudent(int id, String name, int m1, int m2, int m3) {

        int total = m1 + m2 + m3;
        double avg = total / 3.0;

        String grade;

        if (avg >= 90)
            grade = "A";
        else if (avg >= 75)
            grade = "B";
        else if (avg >= 60)
            grade = "C";
        else if (avg >= 50)
            grade = "D";
        else
            grade = "F";

        return new Student(id, name, m1, m2, m3, total, avg, grade);
    }
}