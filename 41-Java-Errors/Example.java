// Java Errors and Common Mistakes
// This guide explains different types of errors in Java and how to spot and fix them.

public class Main {
    public static void main(String[] args) {
        // -------------------------------
        // 1. Compile-Time Errors
        // -------------------------------
        // These are detected by the compiler and prevent the program from running.

        // Example 1: Missing Semicolon
        // int x = 5      // Error: ';' expected
        int x = 5;       // Correct
        System.out.println("Compile-Time Example: " + x);

        // Example 2: Undeclared Variables
        // System.out.println(myVar); // Error: cannot find symbol
        int myVar = 50;   // Declare variable before using
        System.out.println("Declared Variable: " + myVar);

        // Example 3: Mismatched Types
        // int y = "Hello"; // Error: incompatible types
        String y = "Hello"; // Correct type
        System.out.println("Correct Type: " + y);

        // -------------------------------
        // 2. Runtime Errors
        // -------------------------------
        // These occur while the program is running and can crash it.

        // Example 1: Division by Zero
        try {
            int a = 10;
            int b = 0;
            int result = a / b;  // Will throw ArithmeticException
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Runtime Error: Division by zero!");
        }

        // Example 2: Array Index Out of Bounds
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[8]); // Will throw ArrayIndexOutOfBoundsException
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Runtime Error: Array index out of bounds!");
        }

        // -------------------------------
        // 3. Logical Errors
        // -------------------------------
        // Code runs but gives incorrect results.

        int p = 10;
        int q = 2;
        int sum = p - q; // Mistake: subtract instead of add
        System.out.println("Logical Error Example: x + y = " + sum);
        // Expected: 12, Actual: 8

        // Correct logic:
        int correctSum = p + q;
        System.out.println("Correct Result: x + y = " + correctSum);

        // -------------------------------
        // Good Habits to Avoid Errors
        // -------------------------------
        // 1. Use meaningful variable names.
        // 2. Read error messages carefully (look at line numbers and type).
        // 3. Check for missing semicolons or braces.
        // 4. Avoid typos in variable or method names.
        // 5. Test your program with different inputs to catch logical errors.
    }
}

/*
Summary:
1. Compile-Time Errors  -> Prevent code from compiling (syntax, type issues).
2. Runtime Errors       -> Occur during execution (exceptions like ArithmeticException, ArrayIndexOutOfBoundsException).
3. Logical Errors       -> Code runs but produces incorrect results (requires debugging).
4. Debugging Tips       -> Read messages, check code syntax, use meaningful names, test thoroughly.
*/