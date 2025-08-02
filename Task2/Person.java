public class Person {
    // Properties
    private String name;
    private int age;

    // Default constructor
    public Person() {
        this.name = "Unknown";
        this.age = 18; // Default age
    }

    // Parameterized constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        //this.name refers to current object's name.
    }

    // Method to display name and age
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    // Main method to test the class
    public static void main(String[] args) {
        // Object using default constructor
        Person person1 = new Person();
        System.out.println("Person 1 (Default Constructor):");
        person1.displayInfo();

        System.out.println("-----------------------------");

        // Object using parameterized constructor
        Person person2 = new Person("Aswin", 22);
        System.out.println("Person 2 (Parameterized Constructor):");
        person2.displayInfo();
    }
}
