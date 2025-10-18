// Topic: Java Data Types
// - Every variable must have a specified data type.
// - Data types are divided into two groups:
//   1. Primitive types: byte, short, int, long, float, double, boolean, char
//   2. Non-primitive types: String, Arrays, Classes, etc.

// Primitive Data Types

// Integer types (whole numbers)
byte myByte = 100;           // -128 to 127
short myShort = 5000;        // -32,768 to 32,767
int myInt = 100000;          // -2,147,483,648 to 2,147,483,647
long myLong = 15000000000L;  // -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807 (use 'L')

// Floating point types (decimal numbers)
float myFloat = 5.75f;       // 6-7 digits precision (use 'f')
double myDouble = 19.99d;    // 15-16 digits precision (use 'd')

// Scientific notation
float f1 = 35e3f;            // 35 * 10^3
double d1 = 12E4d;           // 12 * 10^4

// Boolean type
boolean isJavaFun = true;
boolean isFishTasty = false;

// Character type
char myGrade = 'B';
        char myVar1 = 65, myVar2 = 66, myVar3 = 67; // ASCII values

// Non-primitive type: String
String greeting = "Hello World";

// Type Safety
// Once a variable is declared with a type, it cannot change type later.
// Example:
// int myNum = 5;
// myNum = "Hello";  // Error
// String myText = "Hi";
// myText = 123;     // Error

// Real-Life Example: Calculating Total Cost
int items = 50;
float costPerItem = 9.99f;
float totalCost = items * costPerItem;
char currency = '$';

System.out.println("Number of items: " + items);
System.out.println("Cost per item: " + costPerItem + currency);
System.out.println("Total cost = " + totalCost + currency);

// The var Keyword (Java 10+)
// - Lets the compiler infer the variable type automatically based on the value assigned.
// - Cannot declare without assigning a value.
// - Type is fixed after initialization.

var x = 5;         // int
var myDoubleVar = 9.98;   // double
var myCharVar = 'D';      // char
var myBooleanVar = true;  // boolean
var myStringVar = "Hello"; // String

// x = 10;   // OK, still int
// x = 9.99; // Error, cannot assign double to int

// Example: Using var with complex types
// Without var
// ArrayList<String> cars = new ArrayList<String>();
// With var
// var cars = new ArrayList<String>();

/*
Summary:
--------
- Primitive types: int, byte, short, long, float, double, boolean, char.
- Non-primitive types: String, Arrays, Classes, etc.
- Numbers: int (whole), double (decimal) are most commonly used.
- Booleans: true/false for conditional logic.
- Char: single character or ASCII value.
- String: sequence of characters, non-primitive.
- var: type inferred automatically, introduced in Java 10.
*/