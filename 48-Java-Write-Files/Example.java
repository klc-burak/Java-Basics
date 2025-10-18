// Java Write To Files
// Writing and appending text files using FileWriter

import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile {
    public static void main(String[] args) {

        // ======================================
        // 1) Write to a File (overwrite mode)
        // ======================================
        try {
            FileWriter myWriter = new FileWriter("filename.txt"); // Create writer
            myWriter.write("Files in Java might be tricky, but it is fun enough!");
            myWriter.close(); // Must close manually
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        // ======================================
        // 2) Write to a File (try-with-resources)
        // ======================================
        try (FileWriter myWriter = new FileWriter("filename.txt")) {
            myWriter.write("Files in Java might be tricky, but it is fun enough!");
            System.out.println("Successfully wrote to the file (auto-closed).");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        // ======================================
        // 3) Append to an Existing File
        // ======================================
        try (FileWriter myWriter = new FileWriter("filename.txt", true)) {
            myWriter.write("\nAppended text!");
            System.out.println("Successfully appended to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        // ======================================
        // Explanation:
        // - FileWriter overwrites file by default
        // - Pass 'true' as the second argument to append
        // - try-with-resources automatically closes the file
        // ======================================

        // Tip:
        // - FileWriter → best for basic text
        // - BufferedWriter → faster for large files
        // - FileOutputStream → for binary data (images, PDFs, etc.)
    }
}