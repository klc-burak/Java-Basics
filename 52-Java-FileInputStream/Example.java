// Java FileInputStream Examples
// Demonstrating how to read text and binary data using FileInputStream

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileInputStreamExample {
    public static void main(String[] args) {

        // -------------------------------------------------
        // 1) Reading a text file using FileInputStream
        // -------------------------------------------------
        try (FileInputStream input = new FileInputStream("filename.txt")) {

            int data;
            while ((data = input.read()) != -1) {
                System.out.print((char) data); // convert byte to character
            }

            System.out.println("\nText file read successfully.");

        } catch (IOException e) {
            System.out.println("Error reading text file.");
        }

        // -------------------------------------------------
        // 2) Copying a binary file (e.g., image)
        // -------------------------------------------------
        try (FileInputStream input = new FileInputStream("image.jpg");
             FileOutputStream output = new FileOutputStream("copy.jpg")) {

            int byteData;
            while ((byteData = input.read()) != -1) {
                output.write(byteData); // write raw byte to new file
            }

            System.out.println("Binary file copied successfully.");

        } catch (IOException e) {
            System.out.println("Error copying binary file.");
        }

        // -------------------------------------------------
        // Summary:
        // - FileInputStream reads raw bytes from any type of file.
        // - Suitable for binary files like images, PDFs, or audio.
        // - When combined with FileOutputStream, it can duplicate any file type.
        // - Use Scanner or BufferedReader for reading text more easily.
        // -------------------------------------------------
    }
}