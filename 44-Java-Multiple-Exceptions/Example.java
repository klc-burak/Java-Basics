// Java Multiple Exceptions Guide
// Handling different exceptions in the same try block

public class Main {
    public static void main(String[] args) {
        // -------------------------------
        // 1. One Try, Many Catch Blocks
        // -------------------------------
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[10]);  // ArrayIndexOutOfBoundsException
            int result = 10 / 0;              // ArithmeticException (not reached here)
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index does not exist."); // First matching catch runs
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
        catch (Exception e) {
            System.out.println("Something else went wrong."); // General exception
        }

        // -------------------------------
        // 2. Order Matters
        // -------------------------------
        // Specific exceptions should come first, general Exception last
        try {
            int result = 10 / 0;  // ArithmeticException
        }
        catch (ArithmeticException e) {
            System.out.println("Divide by zero."); // ✔ Reached first
        }
        catch (Exception e) {
            System.out.println("General error."); // Runs only if no specific match
        }

        // -------------------------------
        // 3. Multi-Catch (Java 7+)
        // -------------------------------
        // Handle multiple exceptions in one catch block using |
        try {
            int result = 10 / 0;                // ArithmeticException
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[10]);    // ArrayIndexOutOfBoundsException
        }
        catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Math error or array error occurred.");
        }

        // -------------------------------
        // Key Tips:
        // -------------------------------
        // 1. Always place specific exceptions before general ones.
        // 2. Use multi-catch to avoid repetitive code when handling similar exceptions.
        // 3. Exception order affects which catch block executes.
    }
}