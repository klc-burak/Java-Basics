// Java BufferedReader and BufferedWriter Example
// Demonstrating efficient text file reading and writing using buffers

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReadExample {
    public static void main(String[] args) {

        // Reading from a text file using BufferedReader
        try (BufferedReader reader = new BufferedReader(new FileReader("filename.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) { // read one line at a time
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
            e.printStackTrace();
        }

        // -------------------------------------------------
        // Summary:
        // - BufferedReader reads text efficiently, line by line.
        // - BufferedWriter writes text efficiently, with support for new lines.
        // - Both use a memory buffer, which improves performance for large files.
        // - Ideal for large text files or frequent read/write operations.
        // -------------------------------------------------
    }
}