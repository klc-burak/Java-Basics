// Topic: Java Strings
// Strings are used to store text values in Java.
// A String is actually an object that contains methods for text manipulation.


// Creating Strings
String greeting = "Hello"; // Basic String declaration


// String Length
// Use length() method to find the number of characters in a string.

String txt = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
System.out.println("The length of the txt string is: " + txt.length()); // 26


// Common String Methods
// - toUpperCase(): Converts text to uppercase
// - toLowerCase(): Converts text to lowercase

String text = "Hello World";
System.out.println(text.toUpperCase()); // HELLO WORLD
System.out.println(text.toLowerCase()); // hello world


// Finding Characters
// - indexOf(): Finds the position of the first occurrence of a substring
// - charAt(): Accesses a character by index (starting from 0)

String sentence = "Please locate where 'locate' occurs!";
System.out.println(sentence.indexOf("locate")); // 7

String word = "Hello";
System.out.println(word.charAt(0)); // H
        System.out.println(word.charAt(4)); // o


// Comparing Strings
// Use equals() to compare string values.

String txt1 = "Hello";
String txt2 = "Hello";
String txt3 = "Greetings";
String txt4 = "Great things";

System.out.println(txt1.equals(txt2)); // true
System.out.println(txt3.equals(txt4)); // false


// Removing Whitespace
// Use trim() to remove spaces from start and end of a string.

String messy = "   Hello World   ";
System.out.println("Before: [" + messy + "]");
System.out.println("After:  [" + messy.trim() + "]");


// String Concatenation (Combining Strings)
// Use '+' operator or concat() method to join strings.

String firstName = "John";
String lastName = "Doe";
System.out.println(firstName + " " + lastName); // John Doe

// You can mix text and variables:
String name = "John";
int age = 25;
System.out.println("My name is " + name + " and I am " + age + " years old.");
// Output: My name is John and I am 25 years old.


// Using concat() method
String first = "Java ";
String second = "is ";
String third = "fun!";
String result = first.concat(second).concat(third);
System.out.println(result); // Java is fun!

// Note: '+' is shorter and preferred by most developers.


// Adding Numbers and Strings
// '+' is used for both addition (numbers) and concatenation (strings).

int num1 = 10;
int num2 = 20;
int total = num1 + num2; // 30 (addition)
System.out.println("Addition result: " + total);

String s1 = "10";
String s2 = "20";
String combined = s1 + s2; // "1020" (string concatenation)
System.out.println("Concatenation result: " + combined);

String s3 = "10";
int n = 20;
String mixed = s3 + n; // "1020" (string concatenation)
System.out.println("Mixed type result: " + mixed);


// Strings - Special Characters (Escape Sequences)
// Some characters (like quotes or backslashes) need to be escaped using '\'.

// Common escape sequences:
/*
\' → Single quote
\" → Double quote
\\ → Backslash
\n → New line
\t → Tab
\b → Backspace
\r → Carriage Return
\f → Form Feed
*/

// Examples:

String ex1 = "We are the so-called \"Vikings\" from the north.";
System.out.println(ex1);
// Output: We are the so-called "Vikings" from the north.

String ex2 = "It\'s alright.";
System.out.println(ex2);
// Output: It's alright.

String ex3 = "The character \\ is called backslash.";
System.out.println(ex3);
// Output: The character \ is called backslash.

// Example using new line and tab:
String formatted = "Hello\n\tWorld!";
System.out.println(formatted);
/*
Output:
Hello
    World!
*/

// Commonly used escape characters → \n, \", \\