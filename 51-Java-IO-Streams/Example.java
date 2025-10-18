// Java I/O Streams
// Demonstrating the difference between Byte Streams and Character Streams

import java.io.*;

public class IOStreamsExample {
    public static void main(String[] args) {

        // ======================================
        // 1) Byte Streams - Work with Binary Data
        // ======================================
        // Example: Copying a binary file (e.g., image, PDF)
        try (FileInputStream inputStream = new FileInputStream("input.bin");
             FileOutputStream outputStream = new FileOutputStream("output.bin")) {

            int byteData;
            while ((byteData = inputStream.read()) != -1) {
                outputStream.write(byteData);
            }

            System.out.println("Binary file copied successfully using Byte Streams.");

        } catch (IOException e) {
            System.out.println("An error occurred while handling binary data.");
            e.printStackTrace();
        }

        // ======================================
        // 2) Character Streams - Work with Text Data
        // ======================================
        // Example: Reading and writing text files
        try (FileReader reader = new FileReader("input.txt");
             FileWriter writer = new FileWriter("output.txt")) {

            int charData;
            while ((charData = reader.read()) != -1) {
                writer.write(charData);
            }

            System.out.println("Text file copied successfully using Character Streams.");

        } catch (IOException e) {
            System.out.println("An error occurred while handling text data.");
            e.printStackTrace();
        }

        // ======================================
        // Summary:
        // - Byte Streams (FileInputStream / FileOutputStream): Handle raw binary data
        // - Character Streams (FileReader / FileWriter): Handle human-readable text
        // - Both extend from InputStream and OutputStream classes in java.io
        // ======================================
    }
}