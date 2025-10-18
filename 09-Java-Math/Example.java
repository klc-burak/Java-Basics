// Topic: Java Math
// The Java Math class provides many methods for performing mathematical operations.
// You don't need to create a Math object — all methods are static and can be called directly.


// Math.max(x, y)
// Returns the highest value between x and y.

System.out.println(Math.max(5, 10)); // 10


// Math.min(x, y)
// Returns the lowest value between x and y.

System.out.println(Math.min(5, 10)); // 5


// Math.sqrt(x)
// Returns the square root of a number.

System.out.println(Math.sqrt(64)); // 8.0


// Math.abs(x)
// Returns the absolute (positive) value of a number.

System.out.println(Math.abs(-4.7)); // 4.7


// Math.pow(x, y)
// Returns x raised to the power of y (x^y).
// Always returns a double even if the result is a whole number.

System.out.println(Math.pow(2, 8)); // 256.0
// Explanation: 2 * 2 * 2 * 2 * 2 * 2 * 2 * 2 = 256


// Rounding Methods
// Java provides multiple ways to round numbers.

// Math.round(x) → rounds to nearest integer (returns long)
// Math.ceil(x)  → rounds up (smallest integer ≥ x)
// Math.floor(x) → rounds down (largest integer ≤ x)

System.out.println(Math.round(4.6));  // 5
System.out.println(Math.ceil(4.1));   // 5.0
System.out.println(Math.floor(4.9));  // 4.0


// Random Numbers
// Math.random() returns a random double between 0.0 (inclusive) and 1.0 (exclusive).

System.out.println(Math.random()); // e.g., 0.3829485719


// To get a random integer between 0 and 100:
int randomNum = (int)(Math.random() * 101);
System.out.println(randomNum); // any integer from 0 to 100


// Tip:
// - Math.random() → returns double
// - (int) cast → converts it to integer
// Example formula for custom ranges:
// (int)(Math.random() * (max - min + 1)) + min;
// Example for 50–100 range:
int randomRange = (int)(Math.random() * (100 - 50 + 1)) + 50;
System.out.println(randomRange); // any integer between 50 and 100


// Summary
/*
Math.max(x, y)   → largest number
Math.min(x, y)   → smallest number
Math.sqrt(x)     → square root
Math.abs(x)      → absolute (positive) value
Math.pow(x, y)   → x^y (x to the power of y)
Math.round(x)    → rounds to nearest integer
Math.ceil(x)     → rounds up
Math.floor(x)    → rounds down
Math.random()    → random number between 0.0 and 1.0
*/