package Business;

import Entity.Employee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class EmployeeBusiness {
    private static final EmployeeBusiness INSTANCE = new EmployeeBusiness();
    private final List<Employee> employeeList = new ArrayList<>();

    private EmployeeBusiness() {
    }

    public static EmployeeBusiness getInstance() {
        return INSTANCE;
    }

    public void displayEmployeeList() {
        if (employeeList.isEmpty()) {
            System.out.println("Danh sach nhan vien dang trong.");
            return;
        }

        printTableHeader();
        employeeList.forEach(Employee::displayData);
    }

    public void addEmployee(Scanner scanner) {
        Employee employee = new Employee();
        employee.inputData(scanner, employeeList);
        employeeList.add(employee);
        System.out.println("Them nhan vien thanh cong.");
    }

    public void updateEmployeeById(Scanner scanner) {
        if (employeeList.isEmpty()) {
            System.out.println("Danh sach nhan vien dang trong.");
            return;
        }

        System.out.print("Nhap ma nhan vien can cap nhat: ");
        String empId = scanner.nextLine().trim();

        Optional<Employee> employeeOptional = findById(empId);
        if (!employeeOptional.isPresent()) {
            System.out.println("Khong tim thay nhan vien.");
            return;
        }

        Employee employee = employeeOptional.get();
        System.out.println("De trong neu muon giu nguyen gia tri hien tai.");

        System.out.printf("Ten hien tai (%s), ten moi: ", employee.getEmpName());
        String newName = scanner.nextLine().trim();
        if (!newName.isEmpty()) {
            employee.setEmpName(newName);
        }

        Integer newAge = readOptionalAge(scanner, employee.getAge());
        if (newAge != null) {
            employee.setAge(newAge);
        }

        Double newSalary = readOptionalSalary(scanner, employee.getSalary());
        if (newSalary != null) {
            employee.setSalary(newSalary);
        }

        System.out.println("Cap nhat nhan vien thanh cong.");
    }

    public void deleteEmployeeById(Scanner scanner) {
        if (employeeList.isEmpty()) {
            System.out.println("Danh sach nhan vien dang trong.");
            return;
        }

        System.out.print("Nhap ma nhan vien can xoa: ");
        String empId = scanner.nextLine().trim();

        boolean removed = employeeList.removeIf(employee -> employee.getEmpId().equalsIgnoreCase(empId));
        if (removed) {
            System.out.println("Xoa nhan vien thanh cong.");
        } else {
            System.out.println("Khong tim thay nhan vien.");
        }
    }

    public void searchEmployeeByName(Scanner scanner) {
        if (employeeList.isEmpty()) {
            System.out.println("Danh sach nhan vien dang trong.");
            return;
        }

        System.out.print("Nhap ten nhan vien can tim: ");
        String keyword = scanner.nextLine().trim().toLowerCase(Locale.ROOT);

        List<Employee> result = employeeList.stream()
                .filter(employee -> employee.getEmpName().toLowerCase(Locale.ROOT).contains(keyword))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Khong co nhan vien nao phu hop tu khoa.");
            return;
        }

        printTableHeader();
        result.forEach(Employee::displayData);
    }

    public void filterExcellentEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("Danh sach nhan vien dang trong.");
            return;
        }

        double averageSalary = employeeList.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);

        List<Employee> excellentEmployees = employeeList.stream()
                .filter(employee -> employee.getSalary() >= averageSalary)
                .collect(Collectors.toList());

        if (excellentEmployees.isEmpty()) {
            System.out.println("Khong tim thay nhan vien xuat sac.");
            return;
        }

        System.out.printf("Danh sach nhan vien xuat sac (luong >= trung binh %.2f):%n", averageSalary);
        printTableHeader();
        excellentEmployees.forEach(Employee::displayData);
    }


    private Optional<Employee> findById(String empId) {
        return employeeList.stream()
                .filter(employee -> employee.getEmpId().equalsIgnoreCase(empId))
                .findFirst();
    }

    private Integer readOptionalAge(Scanner scanner, int currentAge) {
        while (true) {
            System.out.printf("Tuoi hien tai (%d), tuoi moi: ", currentAge);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return null;
            }

            try {
                int age = Integer.parseInt(input);
                if (age < 18) {
                    System.out.println("Tuoi phai lon hon hoac bang 18.");
                    continue;
                }
                return age;
            } catch (NumberFormatException ex) {
                System.out.println("Tuoi khong hop le. Vui long nhap so nguyen.");
            }
        }
    }

    private Double readOptionalSalary(Scanner scanner, double currentSalary) {
        while (true) {
            System.out.printf("Luong hien tai (%.2f), luong moi: ", currentSalary);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return null;
            }

            try {
                double salary = Double.parseDouble(input);
                if (salary <= 0) {
                    System.out.println("Luong phai lon hon 0.");
                    continue;
                }
                return salary;
            } catch (NumberFormatException ex) {
                System.out.println("Luong khong hop le. Vui long nhap so.");
            }
        }
    }

    private void printTableHeader() {
        System.out.printf("%-15s %-25s %-10s %-12s%n", "MaNV", "TenNV", "Tuoi", "Luong");
    }
}
