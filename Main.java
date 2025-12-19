import model.Employee;
import service.EmployeeService;
import exception.EmployeeNotFoundException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = scanner.nextInt();

                        System.out.print("Enter Name: ");
                        String name = scanner.next();

                        System.out.print("Enter Salary: ");
                        double salary = scanner.nextDouble();

                        service.addEmployee(new Employee(id, name, salary));
                        break;

                    case 2:
                        service.viewAllEmployees();
                        break;

                    case 3:
                        System.out.print("Enter Employee ID: ");
                        int searchId = scanner.nextInt();

                        Employee emp = service.searchEmployeeById(searchId);
                        System.out.println(emp);
                        break;

                    case 4:
                        System.out.print("Enter Employee ID to delete: ");
                        int deleteId = scanner.nextInt();

                        service.deleteEmployee(deleteId);
                        break;

                    case 5:
                        System.out.println("Exiting application.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (EmployeeNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
