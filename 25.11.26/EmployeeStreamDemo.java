import java.util.*;
import java.util.stream.*;

class Employee
{
    int id;
    String name;
    String dept;
    double salary;

    Employee(int id, String name, String dept, double salary)
    {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    @Override
    public String toString()
    {
        return "ID: " + id + ", Name: " + name +
               ", Dept: " + dept + ", Salary: " + salary;
    }
}

class EmployeeStreamDemo
{
    public static void main(String[] args)
    {
        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ramu", "IT", 60000),
            new Employee(2, "Rahul", "HR", 40000),
            new Employee(3, "Kiran", "IT", 75000),
            new Employee(4, "Priya", "HR", 55000),
            new Employee(5, "Arun", "Sales", 45000),
            new Employee(6, "Sneha", "Sales", 65000),
            new Employee(7, "Ravi", "IT", 50000)
        );

        // Count employees grouped by department
        Map<String, Long> empCountByDept =
            employees.stream()
                     .collect(Collectors.groupingBy(
                         e -> e.dept,
                         Collectors.counting()
                     ));

        System.out.println("Employee Count by Department:");

        empCountByDept.forEach((dept, count) ->
            System.out.println(dept + " : " + count)
        );

        // Display employees whose salary > 50000
        System.out.println("\nEmployees with salary > 50000:");

        employees.stream()
                 .filter(e -> e.salary > 50000)
                 .forEach(System.out::println);
    }
}