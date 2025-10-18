// Topic: Java Operators
// Operators are used to perform operations on variables and values.
// Example: The '+' operator adds two values together.

int x = 100 + 50; // Basic addition

// Arithmetic Operators
// Used for mathematical operations: +, -, *, /, %, ++, --
// Example with multiple operators:

int a = 10;
int b = 3;

System.out.println("Arithmetic Operators:");
System.out.println(a + b); // Addition → 13
System.out.println(a - b); // Subtraction → 7
System.out.println(a * b); // Multiplication → 30
System.out.println(a / b); // Division (integer) → 3
System.out.println(a % b); // Modulus → 1

int z = 5;
++z; // Increment
System.out.println("Increment: " + z); // 6
--z; // Decrement
System.out.println("Decrement: " + z); // 5

// Note:
// Integer division truncates decimals.
// Use double for precise results.
int intA = 10;
int intB = 3;
System.out.println("Integer division: " + (intA / intB)); // 3

double doubleA = 10.0d;
double doubleB = 3.0d;
System.out.println("Double division: " + (doubleA / doubleB)); // 3.333...


// Incrementing and Decrementing
// Commonly used in loops and counters.
int counter = 5;
++counter; // Increase by 1
System.out.println("Incremented: " + counter); // 6
--counter; // Decrease by 1
System.out.println("Decremented: " + counter); // 5


// Real-Life Example: Counting People
int peopleInRoom = 0;

// 3 people enter
peopleInRoom++;
peopleInRoom++;
peopleInRoom++;
        System.out.println("People after entering: " + peopleInRoom); // 3

// 1 person leaves
peopleInRoom--;
        System.out.println("People after leaving: " + peopleInRoom); // 2


// Assignment Operators
// Used to assign values to variables.
// =, +=, -=, *=, /=, %=, &=, |=, ^=, >>=, <<=

int number = 10;
number += 5; // Same as number = number + 5;
        System.out.println("\nAssignment Operators:");
System.out.println("Result after += : " + number); // 15

// Real-Life Example: Tracking Savings
int savings = 100;
savings += 50; // Add 50 to savings
        System.out.println("Total savings: " + savings); // 150


// Comparison Operators
// Used to compare two values and return true/false
// ==, !=, >, <, >=, <=

int val1 = 5;
int val2 = 3;

System.out.println("\nComparison Operators:");
System.out.println(val1 == val2); // false
System.out.println(val1 != val2); // true
System.out.println(val1 > val2);  // true
System.out.println(val1 < val2);  // false

// Real-Life Example: Voting Age Check
int age = 18;
System.out.println("Old enough to vote? " + (age >= 18)); // true

// Password Length Example
int passwordLength = 5;
System.out.println("Password too short? " + (passwordLength < 8)); // true


// Logical Operators
// Used to combine multiple conditions
// && (AND), || (OR), ! (NOT)

boolean isLoggedIn = true;
boolean isAdmin = false;

System.out.println("\nLogical Operators:");
System.out.println("Regular user: " + (isLoggedIn && !isAdmin)); // true
        System.out.println("Has access: " + (isLoggedIn || isAdmin));   // true
        System.out.println("Not logged in: " + (!isLoggedIn));          // false


// Operator Precedence
// Java follows order of operations when multiple operators are used.
// Example: Multiplication happens before addition.

int result1 = 2 + 3 * 4;     // 2 + (3 * 4) = 14
int result2 = (2 + 3) * 4;   // (2 + 3) * 4 = 20

System.out.println("\nOperator Precedence:");
System.out.println(result1); // 14
System.out.println(result2); // 20

// Tip: Always use parentheses for clarity