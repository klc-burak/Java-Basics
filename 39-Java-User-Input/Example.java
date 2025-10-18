// Java User Input Example Using Scanner
// The Scanner class (java.util package) allows reading user input of different types.

import java.util.Scanner;  // Import the Scanner class

public class Main {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner myObj = new Scanner(System.in);

        // Ask the user for input
        System.out.println("Enter your name, age, and salary:");

        // Read a String input using nextLine()
        String name = myObj.nextLine();

        // Read an integer input using nextInt()
        int age = myObj.nextInt();

        // Read a double input using nextDouble()
        double salary = myObj.nextDouble();

        // Display the collected inputs
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);

        // Close the scanner object to prevent resource leaks
        myObj.close();
    }
}

/*
Scanner Methods Reference:
- nextLine()     : Reads a full line of text (String)
- nextInt()      : Reads an integer (int)
- nextDouble()   : Reads a double value
- nextFloat()    : Reads a float value
- nextBoolean()  : Reads a boolean value
- nextByte()     : Reads a byte value
- nextLong()     : Reads a long value
- nextShort()    : Reads a short value

Notes:
1. The Scanner object reads input from System.in (keyboard input).
2. If the user enters the wrong type (e.g., text for an integer), it will throw an InputMismatchException.
3. Always close the Scanner object after use to avoid resource leaks.
*/