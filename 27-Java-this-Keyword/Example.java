// Java "this" Keyword — Key Notes and Examples

// Definition
// 'this' refers to the current object (the instance of the class that is executing the method or constructor).
// It helps distinguish between class attributes and parameters with the same name.

// Example: Accessing Class Attributes
public class Main {
    int x; // Class variable

    // Constructor with a parameter 'x'
    public Main(int x) {
        this.x = x; // 'this.x' refers to the class variable, 'x' refers to the parameter
    }

    public static void main(String[] args) {
        Main myObj = new Main(5);
        System.out.println("Value of x = " + myObj.x); // Output: Value of x = 5
    }
}

// Explanation:
// Without 'this', writing 'x = x;' would assign the parameter to itself — not the class variable.
// Therefore, 'this' helps clarify that we are referring to the field (attribute) of the object.

// Example: Calling a Constructor from Another Constructor
public class Car {
    int modelYear;
    String modelName;

    // Constructor with one parameter
    public Car(String modelName) {
        // Calls the two-parameter constructor, providing a default year
        this(2020, modelName);
    }

    // Constructor with two parameters
    public Car(int modelYear, String modelName) {
        this.modelYear = modelYear;
        this.modelName = modelName;
    }

    // Method to print car information
    public void printInfo() {
        System.out.println(modelYear + " " + modelName);
    }

    public static void main(String[] args) {
        Car car1 = new Car("Corvette");          // Uses default year 2020
        Car car2 = new Car(1969, "Mustang");     // Uses provided year

        car1.printInfo(); // Output: 2020 Corvette
        car2.printInfo(); // Output: 1969 Mustang
    }
}

// Notes:
// - 'this()' can be used to call another constructor from within a constructor.
// - The call to 'this()' must be the FIRST statement inside a constructor.
// - Use 'this' to:
//   • Resolve naming conflicts between fields and parameters
//   • Call other constructors in the same class
//   • Pass the current object as an argument to another method or constructor (covered later)