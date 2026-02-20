// Concrete implementation that extends EmployeeManager (inheritance)
// Stores Employee objects in an array and implements the operations.

import java.util.Scanner;

public class EmployeeManagerImpl extends EmployeeManager {
    // Array to store employee objects
    private Employee[] employees;
    private int count; // current number of employees
    private Scanner scanner;

    // Constructor: initialize array with a maximum capacity
    public EmployeeManagerImpl(int capacity, Scanner scanner) {
        employees = new Employee[capacity];
        count = 0;
        this.scanner = scanner;
    }

    // Implement addEmployee (uses encapsulated Employee)
    @Override
    public void addEmployee() {
        if (count >= employees.length) {
            System.out.println("Employee list is full. Cannot add more employees.");
            return;
        }

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter Employee Name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Enter Employee Salary: ");
            double salary = Double.parseDouble(scanner.nextLine().trim());

            Employee emp = new Employee(id, name, salary);
            employees[count++] = emp; // store object in array
            System.out.println("Employee Added Successfully");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Employee not added.");
        }
    }

    // Implement displayEmployee
    @Override
    public void displayEmployee() {
        if (count == 0) {
            System.out.println("No employees to display.");
            return;
        }

        System.out.println("ID   Name   Salary");
        for (int i = 0; i < count; i++) {
            // Using Employee's toString for simple formatted output
            System.out.println(employees[i].toString());
        }
    }
}