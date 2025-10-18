// Java Read Files
// Reading text files using Scanner and getting file information

import java.io.File;                  // Import the File class
import java.io.FileNotFoundException; // Import exception class
import java.util.Scanner;             // Import Scanner to read files

public class ReadFileExample {
    public static void main(String[] args) {

        // ======================================
        // 1) Read a File Line by Line
        // ======================================
        File myFile = new File("filename.txt");

        // try-with-resources ensures Scanner is closed automatically
        try (Scanner myReader = new Scanner(myFile)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                System.out.println(data);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        // ======================================
        // 2) Get File Information
        // ======================================
        if (myFile.exists()) {
            System.out.println("\nFile Information:");
            System.out.println("File name: " + myFile.getName());
            System.out.println("Absolute path: " + myFile.getAbsolutePath());
            System.out.println("Writable: " + myFile.canWrite());
            System.out.println("Readable: " + myFile.canRead());
            System.out.println("File size in bytes: " + myFile.length());
        } else {
            System.out.println("The file does not exist.");
        }

        // ======================================
        // Notes:
        // Scanner → easy for text, parsing numbers or words
        // BufferedReader → faster for large text files
        // FileInputStream → best for binary files (images, PDFs, audio)
        // ======================================
    }
}