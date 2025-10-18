// Java Packages & API — Grouping Related Classes for Better Organization

// A package in Java groups related classes and interfaces together,
// similar to how folders organize files on a computer.

// TYPES OF PACKAGES
// - Built-in Packages (from Java API, e.g., java.util, java.io, java.net)
// - User-defined Packages (created by the programmer)

// ------------------- BUILT-IN PACKAGES -------------------

// Example: Importing a single class (Scanner)
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        // Using the Scanner class to get user input
        Scanner myObj = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = myObj.nextLine();
        System.out.println("Hello, " + name + "!");
        myObj.close();
    }
}

// Notes:
// - java.util → is the package name
// - Scanner → is the class inside that package
// - nextLine() → is a method from Scanner used to read user input
// - Always close the Scanner with .close() when done

// You can also import all classes from a package:
import java.util.*;  // Imports everything in java.util (e.g., Scanner, Random, Date, etc.)

// ------------------- USER-DEFINED PACKAGES -------------------

// To create your own package:
// Create a directory structure like:
//     └── root
//         └── mypack
//             └── MyPackageClass.java
//
// Inside MyPackageClass.java, define your package:
        package mypack;

public class MyPackageClass {
    public static void main(String[] args) {
        System.out.println("This is my custom package!");
    }
}


// ------------------- KEY TAKEAWAYS -------------------
// - Packages help avoid name conflicts (e.g., two classes named "Main").
// - Package names should be lowercase.
// - Built-in packages can be imported using 'import'.
// - You can import a single class or all classes in a package (*).