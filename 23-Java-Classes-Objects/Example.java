// Java Classes and Objects

// Java is object-oriented: everything is associated with classes and objects
// Example: A car is an object with attributes (weight, color) and methods (drive, brake)

// A Class is a blueprint for creating objects

// Create a class named Main with a variable x
public class Main {
    int x = 5; // attribute of the class

    public static void main(String[] args) {
        // Create an object of the Main class
        Main myObj = new Main();
        System.out.println(myObj.x); // Access object attribute
    }
}
// Output: 5

// Multiple Objects Example
public class MainMultiple {
    int x = 5;

    public static void main(String[] args) {
        // Create multiple objects of the same class
        MainMultiple obj1 = new MainMultiple();
        MainMultiple obj2 = new MainMultiple();

        System.out.println(obj1.x); // 5
        System.out.println(obj2.x); // 5
    }
}

// Using Multiple Classes
// Main.java
public class Main {
    int x = 5;
}

// Second.java
class Second {
    public static void main(String[] args) {
        // Create an object of Main in another class
        Main myObj = new Main();
        System.out.println(myObj.x);
    }
}
// Compile:
// javac Main.java
// javac Second.java
// Run:
// java Second
// Output: 5

// Key points:
// - A class is a blueprint for objects
// - Objects are created using 'new' keyword
// - Each object has its own copy of class attributes
// - Classes can interact by creating objects of one class inside another