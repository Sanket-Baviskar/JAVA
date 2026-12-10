// ASSIGNMENT 06 – EMPLOYEE STREAMS
import java.util.*;
import java.util.stream.Collectors;

class Employee {
    String name;
    String dept;
    double salary;

    Employee(String name, String dept, double salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    public static void main(String[] args) {
        List<Employee> e = new ArrayList<>();

        e.add(new Employee("Tejas", "IT", 50000));
        e.add(new Employee("amit", "IT", 60000));
        e.add(new Employee("Raju", "HR", 90000));

        // 1. Average salary per department
        Map<String, Double> average = e.stream().collect(
            Collectors.groupingBy(
                emp -> emp.dept,
                Collectors.averagingDouble(emp -> emp.salary)
            )
        );
        System.out.println("Average Salary: " + average);

        // 2. Highest & lowest headcount department
        Map<String, Long> headcount = e.stream().collect(
            Collectors.groupingBy(
                emp -> emp.dept,
                Collectors.counting()
            )
        );

        String highest = Collections.max(
            headcount.entrySet(),
            Map.Entry.comparingByValue()
        ).getKey();

        String lowest = Collections.min(
            headcount.entrySet(),
            Map.Entry.comparingByValue()
        ).getKey();

        System.out.println("Highest Headcount Department: " + highest);
        System.out.println("Lowest Headcount Department: " + lowest);

        // 3. Filter employees by salary threshold
        System.out.println("Employees with salary > 50000:");
        e.stream()
            .filter(emp -> emp.salary > 50000)
            .forEach(emp -> System.out.println(emp.name));
    }
}