package Presentation;

import Business.EmployeeBusiness;

import java.util.Scanner;

public class Employmanagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeBusiness employeeBusiness = EmployeeBusiness.getInstance();

        int choice;
        do {
            printMenu();
            choice = readMenuChoice(sc);

            switch (choice) {
                case 1:
                    employeeBusiness.displayEmployeeList();
                    break;
                case 2:
                    employeeBusiness.addEmployee(sc);
                    break;
                case 3:
                    employeeBusiness.updateEmployeeById(sc);
                    break;
                case 4:
                    employeeBusiness.deleteEmployeeById(sc);
                    break;
                case 5:
                    employeeBusiness.searchEmployeeByName(sc);
                    break;
                case 6:
                    employeeBusiness.filterExcellentEmployees();
                    break;
                case 7:
                    break;
                case 8:
                    System.out.println("Exit program.");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose from 1 to 8.");
            }
        } while (choice != 8);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("********************QUAN LY NHAN VIEN********************");
        System.out.println("1. Hien thi danh sach toan bo nhan vien");
        System.out.println("2. Them moi nhan vien");
        System.out.println("3. Cap nhat thong tin nhan vien theo ma");
        System.out.println("4. Xoa nhan vien theo ma");
        System.out.println("5. Tim kiem nhan vien theo ten");
        System.out.println("6. Loc danh sach nhan vien xuat sac");
        System.out.println("7. Sap xep nhan vien giam dan theo luong");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            if (!scanner.hasNextLine()) {
                return 8;
            }

            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.print("Invalid input. Please enter a number from 1 to 8: ");
            }
        }
    }
}
