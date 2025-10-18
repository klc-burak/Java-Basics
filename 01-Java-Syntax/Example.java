// Topic: Java Syntax
// - Every Java program must be written inside a class.
// - The class name should start with an uppercase letter.
// - The filename must match the class name (e.g., Main.java).
// - Java is case-sensitive: MyClass and myclass are different.
// - Execution always begins with the main() method.
// - Each Java statement ends with a semicolon (;).

// Example: Basic structure of a Java program
public class Main {
    public static void main(String[] args) {
        // Prints "Hello World" to the console
        System.out.println("Hello World");
    }
}

/*
Explanation:
-------------
1. 'public class Main' defines a class named 'Main'.
   - Must be saved as Main.java.

2. The main() method is the entry point of every Java program.
   - Syntax: public static void main(String[] args)
   - Any code inside this method will be executed when the program runs.

3. System.out.println("Hello World");
   - System → built-in Java class.
   - out → object representing the standard output (screen).
   - println() → method that prints a line of text.

4. Curly braces {} define the beginning and end of a block of code.
5. Each statement must end with a semicolon (;).
6. Output of this program: Hello World
*/

// Topic: Statements
// - A statement is a single instruction to be executed by the computer.
// - Think of it like a sentence in English: it must end with a semicolon (;).
// - If you forget the semicolon, Java will show an error ('; expected').

// Example: Single statement
System.out.println("Java is fun!"); // Correct

// Example: Missing semicolon (will cause an error)
// System.out.println("Java is fun!") // Error: ';' expected

/*
Tip:
----
Always end each statement with a semicolon (;)
to avoid syntax errors.
*/

// Topic: Multiple Statements
// - Java executes statements in the order they appear (top to bottom).

// Example:
System.out.println("Hello World!");
System.out.println("Have a good day!");
System.out.println("Learning Java is fun!");

// Execution Order:
// 1 → Prints "Hello World!"
// 2 → Prints "Have a good day!"
// 3 → Prints "Learning Java is fun!"

/*
Summary:
--------
- Code must be inside a class.
- The file name must match the class name.
- main() is the starting point of every Java program.
- Use System.out.println() to print text.
- Each statement ends with a semicolon (;).
- Code executes sequentially, line by line.
*/