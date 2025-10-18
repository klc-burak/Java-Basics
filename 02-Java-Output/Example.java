// Topic: Print Text in Java
// - The println() method is used to print text or values to the screen.
// - Each println() call automatically moves the cursor to a new line.
// - Text (string) values must always be wrapped in double quotes "".

// Example: Printing text
System.out.println("Hello World!");

// You can use multiple println() statements:
System.out.println("Hello World!");
System.out.println("I am learning Java.");
System.out.println("It is awesome!");

// Output:
// Hello World!
// I am learning Java.
// It is awesome!

/*
Notes:
------
- Each println() prints a new line.
- The text must be inside double quotes ("").
- If you forget the quotes, Java will show an error.
*/

// Example with and without quotes
System.out.println("This sentence will work!"); // Correct
// System.out.println(This sentence will produce an error); // Error: Missing quotes

// Topic: The print() Method
// =======================================
// - print() is similar to println(), but it does NOT add a new line at the end.
// - It continues printing on the same line.

// Example:
System.out.print("Hello World! ");
System.out.print("I will print on the same line.");

// Output:
// Hello World! I will print on the same line.

/*
Tip:
----
If you use print(), add a space (" ") manually for better readability.
*/

// Topic: Print Numbers
// - println() can also print numbers.
// - Numbers should NOT be inside double quotes.

// Example:
System.out.println(3);
System.out.println(358);
System.out.println(50000);

// Output:
// 3
// 358
// 50000

// Topic: Print Calculations
// - You can perform mathematical operations inside println() directly.

// Example:
System.out.println(3 + 3);  // Output: 6
System.out.println(2 * 5);  // Output: 10

/*
Summary:
--------
- Use println() to print text or numbers (adds new line).
- Use print() to print on the same line.
- Text must be inside double quotes.
- Numbers and calculations are written without quotes.
*/