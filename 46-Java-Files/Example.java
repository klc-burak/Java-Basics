// Java Files
// Working with files using the File class from java.io package

import java.io.File;

public class Main {
    public static void main(String[] args) {

        // -------------------------------
        // 1. Create File Object
        // -------------------------------
        // Specify the file name or directory name
        File myObj = new File("filename.txt");

        // -------------------------------
        // 2. Check File Information
        // -------------------------------
        if (myObj.exists()) {
            System.out.println("File name: " + myObj.getName());
            System.out.println("Absolute path: " + myObj.getAbsolutePath());
            System.out.println("Writable: " + myObj.canWrite());
            System.out.println("Readable: " + myObj.canRead());
            System.out.println("File size in bytes: " + myObj.length());
        }
        else {
            System.out.println("The file does not exist.");
        }

        // -------------------------------
        // File Class - Common Methods
        // -------------------------------
        // canRead()         → Tests whether the file is readable
        // canWrite()        → Tests whether the file is writable
        // createNewFile()   → Creates an empty file
        // delete()          → Deletes a file
        // exists()          → Tests whether the file exists
        // getName()         → Returns the name of the file
        // getAbsolutePath() → Returns the absolute path of the file
        // length()          → Returns the file size in bytes
        // list()            → Returns files in a directory
        // mkdir()           → Creates a directory

        // Next: Learn how to create, write, read, and delete files in Java
    }
}