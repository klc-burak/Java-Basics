// ========================================
// Java Lambda Expressions
// ========================================
// Lambda expressions were added in Java 8.
// They are anonymous functions (short blocks of code) that can take parameters and return a value.

// ========================================
// 1. Lambda Syntax
// ========================================
// Single parameter, single expression:
parameter -> expression

// Multiple parameters:
        (parameter1, parameter2) -> expression

// For multiple statements, use braces {} and return if needed:
        (parameter1, parameter2) -> {
        // multiple statements
        return result;
        }

// ========================================
// 2. Using Lambdas in forEach
// ========================================

import java.util.ArrayList;

public class MainForEach {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(9);
        numbers.add(8);
        numbers.add(1);

        // Lambda expression directly in forEach
        numbers.forEach((n) -> {
            System.out.println(n);
        });
    }
}

// ========================================
// 3. Storing a Lambda in a Variable
// ========================================

import java.util.function.Consumer;

public class MainLambdaVariable {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(9);
        numbers.add(8);
        numbers.add(1);

        // Store lambda in a variable of functional interface type
        Consumer<Integer> printNumber = (n) -> { System.out.println(n); };

        // Use the lambda
        numbers.forEach(printNumber);
    }
}

// ========================================
// 4. Lambdas as Method Parameters
// ========================================

// Functional interface: must have only one abstract method
interface StringFunction {
    String run(String str);
}

public class MainLambdaParameter {
    public static void main(String[] args) {
        StringFunction exclaim = (s) -> s + "!";
        StringFunction ask = (s) -> s + "?";

        printFormatted("Hello", exclaim); // Outputs: Hello!
        printFormatted("Hello", ask);     // Outputs: Hello?
    }

    // Method taking a functional interface as parameter
    public static void printFormatted(String str, StringFunction format) {
        String result = format.run(str);
        System.out.println(result);
    }
}

// ========================================
// 5. Anonymous Class vs Lambda
// ========================================

// Functional interface (one abstract method)
interface Greeting {
    void sayHello();
}

// Anonymous class
class MainAnonymous {
    public static void main(String[] args) {
        Greeting g1 = new Greeting() {
            public void sayHello() {
                System.out.println("Hello from anonymous class");
            }
        };
        g1.sayHello();
    }
}

// Lambda expression
class MainLambda {
    public static void main(String[] args) {
        Greeting g2 = () -> System.out.println("Hello from lambda");
        g2.sayHello();
    }
}

// ========================================
// Rule of thumb:
// Use lambda expressions for short, single-method interfaces.
// Use anonymous classes when multiple methods or additional fields are needed.