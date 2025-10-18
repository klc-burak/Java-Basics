// Java BufferedWriter Example
// Demonstrates writing and appending text efficiently using BufferedWriter

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriterExample {
    public static void main(String[] args) {

        // -------------------------------------------------
        // 1) Write to a text file (overwrite mode)
        // -------------------------------------------------
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("filename.txt"))) {
            bw.write("First line");
            bw.newLine(); // insert line break
            bw.write("Second line");
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("Error writing file.");
            e.printStackTrace();
        }

        // -------------------------------------------------
        // 2) Append new content to the same file
        // -------------------------------------------------
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("filename.txt", true))) {
            bw.newLine(); // move to a new line before appending
            bw.write("Appended line");
            System.out.println("Successfully appended to the file.");
        } catch (IOException e) {
            System.out.println("Error writing file.");
            e.printStackTrace();
        }

        // -------------------------------------------------
        // Summary:
        // - BufferedWriter works with FileWriter to write text efficiently.
        // - write() adds text, and newLine() creates a line break.
        // - Use append mode (true) to add text instead of overwriting.
        // - Ideal for large text files or frequent write operations.
        // -------------------------------------------------
    }
}