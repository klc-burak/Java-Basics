// Topic: Java Type Casting
// Type casting = converting one data type into another.
// Example: turning an int into a double.

// Widening Casting (Automatic)
// Converting a smaller type to a larger type size (no data loss).
// byte -> short -> char -> int -> long -> float -> double

int myInt = 9;
double myDouble = myInt; // Automatic casting: int → double

System.out.println("Widening Casting:");
System.out.println("Integer value: " + myInt);    // Outputs 9
System.out.println("Double value: " + myDouble);  // Outputs 9.0


// Narrowing Casting (Manual)
// Converting a larger type to a smaller type size (possible data loss).
// double -> float -> long -> int -> char -> short -> byte

double myDouble2 = 9.78d;
int myInt2 = (int) myDouble2; // Manual casting: double → int

System.out.println("\nNarrowing Casting:");
System.out.println("Double value: " + myDouble2); // Outputs 9.78
System.out.println("Integer value: " + myInt2);   // Outputs 9 (decimal dropped)


// Real-Life Example: Score Percentage
// Calculate the percentage of a user's score relative to the maximum score.
// We use casting to ensure accurate floating-point division.

int maxScore = 500;     // Maximum possible score
int userScore = 423;    // User's actual score

// Convert userScore to double before division to avoid integer division
double percentage = (double) userScore / maxScore * 100.0d;

System.out.println("\nReal-Life Example:");
System.out.println("User's percentage is " + percentage + "%");


// Notes & Summary
/*
Summary:
-----------
✔ Widening casting (automatic): smaller → larger type (safe)
✔ Narrowing casting (manual): larger → smaller type (may lose data)

✔ Always use parentheses for narrowing casts.
✔ Casting is essential when mixing integer and floating-point calculations.

Example:
int x = 5;
int y = 2;
System.out.println(x / y);             // Outputs 2 (integer division)
System.out.println((double) x / y);    // Outputs 2.5 (floating-point division)
*/