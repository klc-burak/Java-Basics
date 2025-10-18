// Java Delete Files and Folders
// Deleting files and empty directories using the File class

import java.io.File;

public class DeleteExample {
    public static void main(String[] args) {

        // ======================================
        // 1) Delete a File
        // ======================================
        File myFile = new File("filename.txt");

        if (myFile.delete()) {
            System.out.println("Deleted the file: " + myFile.getName());
        } else {
            System.out.println("Failed to delete the file.");
        }

        // ======================================
        // 2) Delete an Empty Folder
        // ======================================
        File myFolder = new File("C:\\Users\\MyName\\Test"); // Change path as needed

        if (myFolder.delete()) {
            System.out.println("Deleted the folder: " + myFolder.getName());
        } else {
            System.out.println("Failed to delete the folder. Make sure it is empty.");
        }

        // ======================================
        // Notes:
        // - Files can be deleted directly with delete()
        // - Folders must be empty to delete using delete()
        // - For non-empty folders, recursive deletion is needed
        // ======================================
    }
}