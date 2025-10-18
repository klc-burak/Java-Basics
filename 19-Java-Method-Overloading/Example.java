// Java Method Overloading
// Method overloading allows multiple methods to share the same name
// as long as they have different parameter lists (different number or types of parameters).


// EXAMPLE — Separate Methods for Different Data Types
public class Main {
    static int plusMethodInt(int x, int y) {
        return x + y;
    }

    static double plusMethodDouble(double x, double y) {
        return x + y;
    }

    public static void main(String[] args) {
        int myNum1 = plusMethodInt(8, 5);
        double myNum2 = plusMethodDouble(4.3, 6.26);
        System.out.println("int: " + myNum1);
        System.out.println("double: " + myNum2);
    }
}
// Output:
// int: 13
// double: 10.56
// → Here, two separate methods do the same operation for different data types.


// EXAMPLE — Method Overloading (Better Approach)
public class Main {
    static int plusMethod(int x, int y) {
        return x + y;
    }

    static double plusMethod(double x, double y) {
        return x + y;
    }

    public static void main(String[] args) {
        int myNum1 = plusMethod(8, 5);
        double myNum2 = plusMethod(4.3, 6.26);
        System.out.println("int: " + myNum1);
        System.out.println("double: " + myNum2);
    }
}
// Output:
// int: 13
// double: 10.56
// → Same method name ("plusMethod"), but Java decides which one to use
// based on the type of arguments provided.


// KEY POINTS:
// - Method overloading improves code readability and reusability.
// - You can overload a method by changing:
//   1. Number of parameters
//   2. Type of parameters
// - The return type alone is not enough to distinguish overloaded methods.