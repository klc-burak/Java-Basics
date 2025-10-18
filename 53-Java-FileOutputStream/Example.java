// Java FileOutputStream Examples
// Demonstrating how to write and append both text and binary data

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamExample {
    public static void main(String[] args) {

        // -------------------------------------------------
        // 1) Writing a text file using FileOutputStream
        // -------------------------------------------------
        String text = "Hello World!";
        try (FileOutputStream output = new FileOutputStream("filename.txt")) {
            output.write(text.getBytes()); // convert string to bytes and write
            System.out.println("Successfully wrote to file.");
        } catch (IOException e) {
            System.out.println("Error writing file.");
            e.printStackTrace();
        }

        // -------------------------------------------------
        // 2) Copying a binary file (e.g., image)
        // -------------------------------------------------
        try (FileInputStream input = new FileInputStream("image.jpg");
             FileOutputStream output = new FileOutputStream("copy.jpg")) {

            int data;
            while ((data = input.read()) != -1) {
                output.write(data); // write each byte to the new file
            }

            System.out.println("Binary file copied successfully.");

        } catch (IOException e) {
            System.out.println("Error copying binary file.");
            e.printStackTrace();
        }

        // -------------------------------------------------
        // 3) Appending text to an existing file
        // -------------------------------------------------
        String appendedText = "\nAppended text!";
        try (FileOutputStream output = new FileOutputStream("filename.txt", true)) {
            output.write(appendedText.getBytes()); // append new text to the file
            System.out.println("Successfully appended to file.");
        } catch (IOException e) {
            System.out.println("Error appending to file.");
            e.printStackTrace();
        }

        // -------------------------------------------------
        // Summary:
        // - FileOutputStream writes raw bytes to a file.
        // - Works for both text and binary data.
        // - Use append mode (true) to keep existing data.
        // - Combine with FileInputStream to copy any file type.
        // - Use FileWriter or BufferedWriter for plain text writing.
        // -------------------------------------------------
    }
}