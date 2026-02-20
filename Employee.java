// Employee.java
// Class to represent an employee with encapsulated fields

public class Employee {
    // Private variables (encapsulation)
    private int id;
    private String name;
    private double salary;

    // Constructor
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getter and Setter methods to access private fields
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    } 

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    } 

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Return a string representation for display
    @Override
    public String toString() {
        return id + "  " + name + "  " + (int)salary;
    }
}