// Java OOP (Object-Oriented Programming)

// OOP stands for Object-Oriented Programming
// Procedural programming focuses on methods and procedures that operate on data
// OOP focuses on objects that contain both data and methods

// Advantages of OOP:
// - Faster and easier to execute
// - Clear program structure
// - DRY principle: reduces code repetition
// - Easier to maintain, modify, and debug
// - Enables reusable applications with less code

// Classes and Objects:
// - Class: a blueprint or template for objects
// - Object: an instance of a class

// Example: Class "Fruit" and its objects
class Fruit {
    String name;
    String color;

    void display() {
        System.out.println("Fruit: " + name + ", Color: " + color);
    }
}

public class Main {
    public static void main(String[] args) {
        // Create objects of the Fruit class
        Fruit apple = new Fruit();
        apple.name = "Apple";
        apple.color = "Red";

        Fruit banana = new Fruit();
        banana.name = "Banana";
        banana.color = "Yellow";

        Fruit mango = new Fruit();
        mango.name = "Mango";
        mango.color = "Orange";

        // Call the display method for each object
        apple.display();
        banana.display();
        mango.display();
    }
}
// Output:
// Fruit: Apple, Color: Red
// Fruit: Banana, Color: Yellow
// Fruit: Mango, Color: Orange

// Key points:
// - A class defines the structure and behavior (variables and methods)
// - Objects are concrete instances of a class
// - Each object has its own copy of the variables defined in the class