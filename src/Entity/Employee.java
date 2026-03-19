package Entity;

import java.util.List;
import java.util.Scanner;

public class Employee {
    private String empId;
    private String empName;
    private int age;
    private double salary;

    public Employee(String emId, String emName, int emAge, double emSalary) {
        this.empId = emId;
        this.empName = emName;
        this.age = emAge;
        this.salary = emSalary;
    }

    public Employee() {
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void inputData(Scanner scanner, List<Employee> employeeList) {
        while (true) {
            System.out.print("Enter Employee ID: ");
            String inputId = scanner.nextLine().trim();
            if (inputId.isEmpty()) {
                System.out.println("Employee ID cannot be empty.");
                continue;
            }

            boolean existed = employeeList.stream()
                    .anyMatch(employee -> employee.getEmpId().equalsIgnoreCase(inputId));
            if (existed) {
                System.out.println("Employee ID already exists. Please enter another ID.");
                continue;
            }
            empId = inputId;
            break;
        }

        while (true) {
            System.out.print("Enter Employee Name: ");
            String inputName = scanner.nextLine().trim();
            if (inputName.isEmpty()) {
                System.out.println("Employee name cannot be empty.");
                continue;
            }
            empName = inputName;
            break;
        }

        while (true) {
            System.out.print("Enter Employee Age (>= 18): ");
            String input = scanner.nextLine().trim();
            try {
                int parsedAge = Integer.parseInt(input);
                if (parsedAge < 18) {
                    System.out.println("Age must be greater than or equal to 18.");
                    continue;
                }
                age = parsedAge;
                break;
            } catch (NumberFormatException ex) {
                System.out.println("Age must be an integer.");
            }
        }

        while (true) {
            System.out.print("Enter Employee Salary (> 0): ");
            String input = scanner.nextLine().trim();
            try {
                double parsedSalary = Double.parseDouble(input);
                if (parsedSalary <= 0) {
                    System.out.println("Salary must be greater than 0.");
                    continue;
                }
                salary = parsedSalary;
                break;
            } catch (NumberFormatException ex) {
                System.out.println("Salary must be a number.");
            }
        }
    }

    public void displayData() {
        System.out.printf("%-15s %-25s %-10d %-12.2f%n", empId, empName, age, salary);
    }
}
