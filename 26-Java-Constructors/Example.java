// Java Constructors
// --------------------

// A constructor is a special method used to initialize objects.
// It runs automatically when an object is created.

public class Main {
    int x; // Class attribute

    // Constructor for the Main class
    public Main() {
        x = 5; // Initialize the attribute
    }

    public static void main(String[] args) {
        Main myObj = new Main(); // Calls the constructor automatically
        System.out.println(myObj.x); // Output: 5
    }
}

// ---------------------------------------------
// Key Points:
// - The constructor name MUST match the class name.
// - Constructors have NO return type (not even void).
// - They are automatically called when an object is created.
// - If you don't define one, Java provides a default constructor.
// - Default constructors don't set any initial values.

// ---------------------------------------------
// Constructor with Parameters
// ---------------------------------------------
// Constructors can take parameters to initialize attributes dynamically.

public class ParameterizedConstructor {
    int x;

    // Constructor with parameter
    public ParameterizedConstructor(int y) {
        x = y; // Assign the parameter value to the attribute
    }

    public static void main(String[] args) {
        ParameterizedConstructor obj = new ParameterizedConstructor(5);
        System.out.println(obj.x); // Output: 5
    }
}

// ---------------------------------------------
// Constructor with Multiple Parameters
// ---------------------------------------------
public class Car {
    int modelYear;
    String modelName;

    // Constructor with two parameters
    public Car(int year, String name) {
        modelYear = year;
        modelName = name;
    }

    public static void main(String[] args) {
        Car myCar = new Car(1969, "Mustang");
        System.out.println(myCar.modelYear + " " + myCar.modelName);
        // Output: 1969 Mustang
    }
}

// ---------------------------------------------
// Summary:
// - Constructors initialize new objects.
// - They run once when the object is created.
// - You can overload constructors (same name, different parameters).
// - Use constructors to ensure objects start with valid data.