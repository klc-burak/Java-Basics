// Java Class Methods
// --------------------

// Methods are blocks of code that perform specific actions.
// In Java, methods are defined inside classes.

// Example 1: Define and call a method
public class Main {
    static void myMethod() {
        System.out.println("Hello World!");
    }

    public static void main(String[] args) {
        myMethod(); // Call the method
    }
}
// Output: Hello World!

// ---------------------------------------------
// Static vs. Public Methods
// ---------------------------------------------

public class StaticVsPublic {
    // Static method
    static void myStaticMethod() {
        System.out.println("Static methods can be called without creating objects");
    }

    // Public (non-static) method
    public void myPublicMethod() {
        System.out.println("Non-static methods must be called by creating objects");
    }

    public static void main(String[] args) {
        myStaticMethod(); // Works (no object needed)
        // myPublicMethod(); // Error

        StaticVsPublic obj = new StaticVsPublic(); // Create an object
        obj.myPublicMethod(); // Works with an object
    }
}

// ---------------------------------------------
// Accessing Methods with an Object
// ---------------------------------------------
public class Car {
    // Define a method without parameters
    public void fullThrottle() {
        System.out.println("The car is going as fast as it can!");
    }

    // Define a method with a parameter
    public void speed(int maxSpeed) {
        System.out.println("Max speed is: " + maxSpeed);
    }

    public static void main(String[] args) {
        Car myCar = new Car();     // Create an object
        myCar.fullThrottle();      // Call method
        myCar.speed(200);          // Call method with argument
    }
}
// Output:
// The car is going as fast as it can!
// Max speed is: 200

// ---------------------------------------------
// Example Explained:
// 1) A class (Car) was created.
// 2) Two methods were added: fullThrottle() and speed(int maxSpeed).
// 3) main() creates an object called myCar.
// 4) myCar calls both methods using dot (.) syntax.

// ---------------------------------------------
// Using Multiple Classes
// ---------------------------------------------
// File 1: Main.java
public class Main {
    public void fullThrottle() {
        System.out.println("The car is going as fast as it can!");
    }

    public void speed(int maxSpeed) {
        System.out.println("Max speed is: " + maxSpeed);
    }
}

// File 2: Second.java
class Second {
    public static void main(String[] args) {
        Main myCar = new Main(); // Create object from another class
        myCar.fullThrottle();
        myCar.speed(200);
    }
}
// Output:
// The car is going as fast as it can!
// Max speed is: 200

// ---------------------------------------------
// Key Points:
// - Methods perform actions and belong to classes.
// - Use dot (.) to access methods through an object.
// - static methods → no object needed.
// - non-static methods → require an object.
// - The filename must match the public class name (Main.java for class Main).