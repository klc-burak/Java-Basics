// Topic: Java Variables
// Variables are containers for storing data values.
// Each variable has a type (such as int, String, float, etc.)
// and a name (such as age, name, x, etc.).

// Variable Types
// String  → Text values, enclosed in double quotes (" ")
// int     → Whole numbers, no decimals
// float   → Decimal numbers (floating-point values)
// char    → Single character, enclosed in single quotes (' ')
// boolean → true or false values

// Example: Declaring and printing a String variable
String name = "John";
System.out.println(name);

// Example: Declaring and printing an int variable
int myNum = 15;
System.out.println(myNum);

// You can declare a variable first, then assign a value later:
int number;
number = 15;
        System.out.println(number);

// Overwriting Variables
// If you assign a new value to an existing variable, the old value is replaced:
int x = 15;
x = 20;  // The old value (15) is now replaced with 20
        System.out.println(x); // Output: 20

// Final (Constant) Variables
// 'final' makes a variable unchangeable (read-only)
final int myFinalNum = 15;
// myFinalNum = 20; // This line would cause an error because the variable is final

// Other Variable Types
int myInt = 5;
float myFloat = 5.99f;
char myChar = 'D';
boolean myBool = true;
String myText = "Hello";

System.out.println(myInt);
System.out.println(myFloat);
System.out.println(myChar);
System.out.println(myBool);
System.out.println(myText);

// Display Variables
// You can print text + variables together using the + operator
String firstName = "John";
System.out.println("Hello " + firstName); // Output: Hello John

// You can combine multiple variables
String lastName = "Doe";
String fullName = firstName + " " + lastName;
System.out.println(fullName); // Output: John Doe

// '+' Operator Meaning
// For text → concatenates strings
// For numbers → performs addition

int a = 5;
int b = 6;
System.out.println(a + b);

// Mixing Text and Numbers
int num1 = 5;
int num2 = 6;

// Without parentheses: numbers are treated as text after the first string
System.out.println("The sum is " + num1 + num2);   // Output: The sum is 56
// With parentheses: arithmetic happens first
System.out.println("The sum is " + (num1 + num2)); // Output: The sum is 11


// Declaring Multiple Variables
        int p = 5, q = 6, r = 50;
System.out.println(p + q + r); // Output: 61

        // Or assign the same value to multiple variables
        int m, n, o;
m = n = o = 50;
        System.out.println(m + n + o); // Output: 150

// Identifiers (Variable Naming Rules)
// - Must start with a letter, $, or _
// - Can contain letters, digits, $ and _
// - Cannot start with a digit
// - Are case-sensitive (myVar ≠ myvar)
// - Cannot use reserved keywords (like int, class, etc.)

// Valid
int minutesPerHour = 60;
int _total = 100;
int $index = 5;

// Invalid examples (will cause errors)
// int 2ndNumber = 5;   // Cannot start with a digit
// int my var = 10;     // Cannot contain spaces
// int int = 20;        // Cannot use reserved keyword

// Constants (Using 'final')
final int MINUTES_PER_HOUR = 60;
final int BIRTHYEAR = 1980;
System.out.println("Minutes per hour: " + MINUTES_PER_HOUR);
System.out.println("Birth year: " + BIRTHYEAR);

// Real-Life Example: Student Data
String studentName = "John Doe";
int studentID = 15;
int studentAge = 23;
float studentFee = 75.25f;
char studentGrade = 'B';

System.out.println("Student name: " + studentName);
System.out.println("Student id: " + studentID);
System.out.println("Student age: " + studentAge);
System.out.println("Student fee: " + studentFee);
System.out.println("Student grade: " + studentGrade);

// Real-Life Example: Area of a Rectangle
int length = 4;
int width = 6;
int area = length * width;

System.out.println("Length is: " + length);
System.out.println("Width is: " + width);
System.out.println("Area of the rectangle is: " + area);

// Summary
/*
- Variables store data values.
- Use 'final' to create constants.
- String, int, float, char, and boolean are common data types.
- '+' joins strings or adds numbers.
- Variable names must follow Java's identifier rules.
*/