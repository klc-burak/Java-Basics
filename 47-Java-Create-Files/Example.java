// Java Create Files
// Using the createNewFile() method to create a new file in Java

import java.io.File;
import java.io.IOException;

public class CreateFile {
    public static void main(String[] args) {
        try {
            // Create a File object representing the file
            File myObj = new File("filename.txt");

            // Attempt to create the file
            if (myObj.createNewFile()) {
                System.out.println("File created: " + myObj.getName());
            } else {
                System.out.println("File already exists.");
            }

        } catch (IOException e) {
            // If an error occurs while creating the file
            System.out.println("An error occurred.");
            e.printStackTrace(); // Prints detailed error info
        }

        // -------------------------------
        // Explanation:
        // - createNewFile() returns true if the file is created
        // - returns false if it already exists
        // - must be enclosed in try...catch since it throws IOException
        // -------------------------------

        // Example: Create file in a specific directory (Windows)
        // File myFile = new File("C:\\Users\\MyName\\filename.txt");
        // (Use double backslashes \\ in Windows paths)

        // On Mac/Linux:
        // File myFile = new File("/Users/MyName/filename.txt");
    }
}