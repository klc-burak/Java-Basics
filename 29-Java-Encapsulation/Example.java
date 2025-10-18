// Java Encapsulation — Hiding Data Using Private Attributes and Get/Set Methods

// Encapsulation is about restricting direct access to class variables
// and providing controlled access via public getter and setter methods.

class Person {
    // Step 1: Make the class variable private (hidden)
    private String name;
    private int age;

    // Step 2: Provide public getter methods to access the private variables
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Step 3: Provide public setter methods to modify the private variables
    public void setName(String newName) {
        this.name = newName; // 'this' refers to the current object's attribute
    }

    public void setAge(int newAge) {
        if (newAge > 0) {    // Optional: add validation for safety
            this.age = newAge;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Person p = new Person();

        // Direct access is not allowed:
        // p.name = "John";    // Error
        // p.age = 30;         // Error

        // Use setter methods to modify private attributes
        p.setName("John");
        p.setAge(30);

        // Use getter methods to read private attributes
        System.out.println("Name: " + p.getName()); // Output: Name: John
        System.out.println("Age: " + p.getAge());   // Output: Age: 30
    }
}

// Key Points about Encapsulation:
// 1. Private attributes cannot be accessed directly from outside the class.
// 2. Public getter and setter methods provide controlled access.
// 3. You can make a variable read-only (getter only) or write-only (setter only).
// 4. Helps in validating data before assigning values (in setters).
// 5. Improves security and maintainability of the code.