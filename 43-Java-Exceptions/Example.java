// Java Exceptions and Try...Catch Guide
// Exception handling lets you manage runtime errors so your program doesn't crash.

public class Main {
    // -------------------------------
    // 1. Basic Try...Catch
    // -------------------------------
    public static void main(String[] args) {
        try {
            int[] myNumbers = {1, 2, 3};
            System.out.println(myNumbers[10]); //This will throw ArrayIndexOutOfBoundsException
        }
        catch (Exception e) {
            // Handles any exception
            System.out.println("Something went wrong.");
        }

        // -------------------------------
        // 2. Try...Catch...Finally
        // -------------------------------
        try {
            int[] myNumbers = {1, 2, 3};
            System.out.println(myNumbers[10]); // Will throw exception
        } catch (Exception e) {
            System.out.println("Caught an error in the array.");
        } finally {
            // Executes regardless of exception
            System.out.println("The try-catch block is finished.");
        }

        // -------------------------------
        // 3. Using the throw keyword
        // -------------------------------
        checkAge(15); // Will throw a custom exception
        checkAge(20); // Will succeed

        // Method demonstrating throw
        static void checkAge(int age) {
            if (age < 18) {
                throw new ArithmeticException("Access denied - You must be at least 18 years old.");
            } else {
                System.out.println("Access granted - You are old enough!");
            }
        }
    }

        // -------------------------------
        // 4. Common Exceptions
        // -------------------------------
        // ArithmeticException - numeric errors, e.g., division by zero
        // ArrayIndexOutOfBoundsException - accessing invalid array index
        // ClassNotFoundException - class not found at runtime
        // FileNotFoundException - file cannot be accessed
        // InputMismatchException - wrong input type
        // IOException - input/output failure
        // NullPointerException - null object access
        // NumberFormatException - string cannot be converted to number
        // StringIndexOutOfBoundsException - invalid string index
    }

/*
Tips:
1. Always use try-catch blocks around code that may throw runtime exceptions.
2. Use finally to execute cleanup code (closing files, releasing resources) regardless of errors.
3. Use throw to create custom exceptions for your business logic.
4. Reading exception messages helps pinpoint the exact cause and line number of the problem.
*/