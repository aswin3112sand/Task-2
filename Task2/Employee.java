// Base class
class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Subclass
public class Employee extends Person {
    String employeeId;
    double salary;

    public Employee(String name, int age, String employeeId, double salary) {
        super(name, age); // Call Person constructor
        this.employeeId = employeeId;
        this.salary = salary;
    }

    public void displayEmployee() {
        displayPerson(); // Call base class method
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: Rs. " + salary);
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Aswin", 24, "EMP101", 45000.0);
        emp.displayEmployee();
    }
}
