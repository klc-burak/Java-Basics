// Java Debugging Guide
// Debugging is the process of finding and fixing errors (bugs) in your code.

public class Main {
    public static void main(String[] args) {
        // -------------------------------
        // 1. Using Print Statements
        // -------------------------------
        // The simplest way to debug is by printing variable values and program flow.

        int x = 10;
        int y = 0;

        System.out.println("Before division"); // Helps trace execution

        try {
            int result = x / y; // This will throw ArithmeticException
            System.out.println("Result: " + result); // This line is never reached if exception occurs
        }
        catch (ArithmeticException e) {
            System.out.println("Caught an exception: Division by zero!");
        }

        // -------------------------------
        // 2. Checking Variable Values
        // -------------------------------
        int age = 17;
        System.out.println("Age: " + age); // Debug: print variable value

        if (age >= 18) {
            System.out.println("Access granted");
        } else {
            System.out.println("Access denied");
        }

        // Change age to test condition:
        age = 19;
        System.out.println("Updated Age: " + age);
        if (age >= 18) {
            System.out.println("Access granted");
        } else {
            System.out.println("Access denied");
        }

        // -------------------------------
        // 3. Using an IDE Debugger
        // -------------------------------
        // Modern IDEs (IntelliJ IDEA, Eclipse, NetBeans) provide powerful debugging tools:
        // - Set breakpoints to pause execution at a specific line
        // - Step through code line by line
        // - Inspect variables in real-time
        // These tools allow more detailed debugging than print statements.

        // -------------------------------
        // 4. Debugging Checklist
        // -------------------------------
        // - Read error messages carefully; they often tell you exactly what is wrong.
        // - Ensure all variables are initialized before use.
        // - Print variables to trace unexpected values.
        // - Watch for off-by-one errors in loops and array indices.
        // - Comment out sections of code to isolate bugs.
    }
}

/*
Tips:
1. Debugging improves with practice. The more you debug, the faster you spot errors.
2. Print statements are useful for small programs or quick checks.
3. IDE debuggers are better for larger programs, allowing step execution and variable inspection.
4. Always test different input values to verify logic and prevent runtime errors.
*/