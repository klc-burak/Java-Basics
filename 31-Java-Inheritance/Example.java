// Example of Inheritance in Java

// Superclass (Parent)
class Vehicle {
    protected String brand = "Ford"; // Vehicle attribute

    public void honk() {             // Vehicle method
        System.out.println("Tuut, tuut!");
    }
}

// Subclass (Child)
class Car extends Vehicle {
    private String modelName = "Mustang"; // Car attribute

    public static void main(String[] args) {
        // Create a myCar object
        Car myCar = new Car();

        // Call the honk() method (from Vehicle class)
        myCar.honk();

        // Display the values of inherited and own attributes
        System.out.println(myCar.brand + " " + myCar.modelName);
    }
}

/*
Explanation:
- The Car class inherits from the Vehicle class using the 'extends' keyword.
- The Car class can access the protected attribute 'brand' and the public method 'honk()' from Vehicle.
- If 'brand' were private, Car would not be able to access it.

Why Use Inheritance?
- It allows code reusability.
- You can reuse attributes and methods from an existing class when creating a new one.

Final Keyword:
- If you don’t want a class to be inherited, mark it as 'final'.

Example:
final class Vehicle {
    // ...
}

class Car extends Vehicle {
    // ...
}

// This will cause a compile-time error:
// "cannot inherit from final Vehicle"
*/