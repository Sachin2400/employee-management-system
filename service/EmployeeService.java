package service;

import model.Employee;
import exception.EmployeeNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    private List<Employee> employeeList = new ArrayList<>();

    public void addEmployee(Employee emp) {
        employeeList.add(emp);
        System.out.println("Employee added successfully.");
    }

    public void viewAllEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee emp : employeeList) {
            System.out.println(emp);
        }
    }

    public Employee searchEmployeeById(int id) throws EmployeeNotFoundException {
        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
    }

    public void deleteEmployee(int id) throws EmployeeNotFoundException {
        Employee emp = searchEmployeeById(id);
        employeeList.remove(emp);
        System.out.println("Employee deleted successfully.");
    }
}
