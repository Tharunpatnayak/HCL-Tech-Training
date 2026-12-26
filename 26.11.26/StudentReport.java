import java.util.*;
import java.io.*;

record Student(int stu_id, String sname, int mrk1, int mrk2, int mrk3,
               int tot, double avg, String grade) {}

public class StudentReport {

    public static void main(String[] args) throws IOException {

        List<Student> students = List.of(
            createStudent(101, "Ramu", 90, 85, 95),
            createStudent(102, "Ravi", 75, 80, 70),
            createStudent(103, "Arjun", 60, 65, 55),
            createStudent(104, "Kiran", 35, 40, 45),
            createStudent(105, "Raju", 95, 92, 98)
        );

        StringBuilder result = new StringBuilder();

        result.append(String.format(
            "%-8s %-12s %-6s %-6s %-6s %-6s %-8s %-6s%n",
            "Stu_ID", "SName", "Mrk1", "Mrk2", "Mrk3",
            "Total", "Average", "Grade"
        ));

        result.append("------------------------------------------------------------------\n");

        students.forEach(s -> result.append(String.format(
            "%-8d %-12s %-6d %-6d %-6d %-6d %-8.2f %-6s%n",
            s.stu_id(), s.sname(), s.mrk1(), s.mrk2(), s.mrk3(),
            s.tot(), s.avg(), s.grade()
        )));

        System.out.println(result);

        try (FileWriter fw = new FileWriter("StudentReport.txt")) {
            fw.write(result.toString());
        }

        System.out.println("Result written successfully into StudentReport.txt");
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