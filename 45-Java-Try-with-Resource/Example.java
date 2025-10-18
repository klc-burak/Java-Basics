// Java try-with-resources Guide
// Automatically closing resources like files or streams

import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        // -------------------------------
        // 1. Old Way (Manual close)
        // -------------------------------
        try {
            FileOutputStream output = new FileOutputStream("filename.txt");
            output.write("Hello".getBytes());
            output.close(); // Must close manually
            System.out.println("Successfully wrote to the file.");
        }
        catch (IOException e) {
            System.out.println("Error writing file.");
        }

        // -------------------------------
        // 2. try-with-resources (Java 7+)
        // -------------------------------
        // Automatically closes the resource, even if an exception occurs
        try (FileOutputStream output = new FileOutputStream("filename.txt")) {
            output.write("Hello".getBytes());
            // No need to call close()
            System.out.println("Successfully wrote to the file.");
        }
        catch (IOException e) {
            System.out.println("Error writing file.");
        }

        // -------------------------------
        // Why Use try-with-resources?
        // -------------------------------
        // 1. Safer: resource is always closed, even during exceptions
        // 2. Cleaner: no manual close() calls
        // 3. Shorter: less boilerplate, easier to read

        // Rule of Thumb:
        // Use try-with-resources whenever working with:
        // - Files
        // - Streams
        // - Database connections
    }
}