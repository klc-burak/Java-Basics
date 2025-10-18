// Topic: Java Booleans
// Used to test conditions, control logic, and make decisions in code.


// Boolean Declaration
// A boolean variable can only hold two values: true or false.

boolean isJavaFun = true;
boolean isFishTasty = false;

System.out.println(isJavaFun);    // true
System.out.println(isFishTasty);  // false


// Boolean Expressions

// A boolean expression evaluates to either true or false.
// Commonly used with comparison operators like >, <, ==, !=, >=, <=

int x = 10;
int y = 9;

System.out.println(x > y);  // true, because 10 > 9
System.out.println(10 > 9); // true, directly in expression


// Equality Check
// The '==' operator checks if two values are equal.

int a = 10;
System.out.println(a == 10); // true
System.out.println(10 == 15); // false


// Real-Life Example
// Check if a person is old enough to vote.

int myAge = 25;
int votingAge = 18;

System.out.println(myAge >= votingAge); // true


// Using Booleans in if...else
// We can use boolean expressions to make decisions.

if (myAge >= votingAge) {
    System.out.println("Old enough to vote!"); // executes if condition is true
}
else {
    System.out.println("Not old enough to vote."); // executes if condition is false
}


// Summary
/*
boolean → data type that stores true or false
==  → equal to
!=  → not equal to
>   → greater than
<   → less than
>=  → greater than or equal to
<=  → less than or equal to

Examples:
- boolean isSunny = false;
- System.out.println(5 > 3);   // true
- System.out.println(10 == 7); // false

Booleans are fundamental in:
- Conditions (if, else, switch)
- Loops (while, for)
- Logic control in programs
*/