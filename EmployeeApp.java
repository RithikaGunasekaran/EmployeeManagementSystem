// EmployeeApp.java
// Main class with menu-driven loop. Demonstrates polymorphism by
// using EmployeeManager reference to call implemented methods.

import java.util.Scanner;

public class EmployeeApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create implementation with capacity for 100 employees
        EmployeeManager manager = new EmployeeManagerImpl(100, scanner);

        boolean running = true;
        while (running) {
            // Menu
            System.out.println();
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    manager.addEmployee(); // polymorphic call
                    break;
                case "2":
                    manager.displayEmployee(); // polymorphic call
                    break;
                case "3":
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}