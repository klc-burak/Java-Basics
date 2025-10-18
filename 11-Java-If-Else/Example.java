// Topic: Java If ... Else Statements
// Conditions let your program make decisions and control the flow.
// if → runs code when condition is true
// else → runs code when condition is false
// else if → adds more conditions
// nested if → places one if inside another
// Logical operators (&&, ||, !) allow combining or reversing conditions.


// Basic if Statement
boolean isRaining = true;

if (isRaining) {
    System.out.println("Bring an umbrella!");
}

// Condition must result in true or false
// Uses comparison operators (<, <=, >, >=, ==, !=)

int x = 20;
int y = 18;

if (x > y) {
    System.out.println("x is greater than y");
}

if (x == 20) {
    System.out.println("x equals 20");
}


// Boolean Variables in Conditions
boolean isLightOn = true;

if (isLightOn) {
    System.out.println("The light is on.");
}

isLightOn = false;

if (isLightOn) {
    System.out.println("The light is on."); // won't print
}
    System.out.println("This line always runs."); // outside if


// Using if Without Braces (risky)
if (20 > 18)
    System.out.println("20 is greater than 18");

// Only the first line after if belongs to it!
int a = 20, b = 18;

if (a > b)
    System.out.println("a > b");
System.out.println("This line runs no matter what!"); // not part of if

// Safer way: always use braces
if (a > b) {
    System.out.println("a > b");
    System.out.println("Both lines are part of the if");
}
    System.out.println("Outside if");


// if ... else Statement
boolean isRainingToday = false;

if (isRainingToday) {
    System.out.println("Bring an umbrella!");
}
else {
    System.out.println("No rain today, enjoy the sun!");
}

int time = 20;
if (time < 18) {
    System.out.println("Good day.");
}
else {
    System.out.println("Good evening.");
}


// else if Statement (multiple conditions)
int weather = 2; // 1=raining, 2=sunny, 3=cloudy

if (weather == 1) {
    System.out.println("Bring an umbrella.");
}
else if (weather == 2) {
    System.out.println("Wear sunglasses.");
}
else {
    System.out.println("Just go outside normally.");
}

// Example with time
int hour = 22;
if (hour < 10) {
    System.out.println("Good morning.");
}
else if (hour < 18) {
    System.out.println("Good day.");
}
else {
    System.out.println("Good evening.");
}


// Short Hand if...else (Ternary Operator)
int t = 20;
String result = (t < 18) ? "Good day." : "Good evening.";
System.out.println(result);


// Nested if Statements
int p = 15;
int q = 25;

if (p > 10) {
    System.out.println("p is greater than 10");
    if (q > 20) {
        System.out.println("q is also greater than 20");
    }
}

// Real-life nested example
int age = 20;
boolean isCitizen = true;

if (age >= 18) {
    System.out.println("Old enough to vote.");
    if (isCitizen) {
        System.out.println("And you are a citizen, so you can vote!");
    }
    else {
        System.out.println("But you must be a citizen to vote.");
    }
}
else {
    System.out.println("Not old enough to vote.");
}


// Logical Operators in Conditions
// && → AND (all must be true)
// || → OR (at least one true)
// !  → NOT (reverses true/false)

int r = 200, s = 33, u = 500;

if (r > s && u > r) {
    System.out.println("Both conditions are true");
}

if (r > s || r > u) {
    System.out.println("At least one condition is true");
}

int m = 33, n = 200;
if (!(m > n)) {
    System.out.println("m is NOT greater than n");
}

// Real access control example
boolean isLoggedIn = true;
boolean isAdmin = false;
int securityLevel = 3;

if (isLoggedIn && (isAdmin || securityLevel <= 2)) {
    System.out.println("Access granted");
}
else {
    System.out.println("Access denied");
}


// Real-Life Practice Examples

// Example 1 - Door code
int doorCode = 1337;
if (doorCode == 1337) {
    System.out.println("Correct code. Door open.");
}
else {
    System.out.println("Wrong code. Door remains closed.");
}

// Example 2 - Positive or Negative
int myNum = 10;
if (myNum > 0) {
    System.out.println("Positive number");
}
else if (myNum < 0) {
    System.out.println("Negative number");
}
else {
    System.out.println("Zero");
}

// Example 3 - Even or Odd
int number = 5;
if (number % 2 == 0) {
    System.out.println(number + " is even");
}
else {
    System.out.println(number + " is odd");
}

// Example 4 - Temperature
int temperature = 30;
if (temperature < 0) {
    System.out.println("It's freezing!");
}
else if (temperature < 20) {
    System.out.println("It's cool.");
}
else {
    System.out.println("It's warm.");
}


// Summary
/*
- if (...) → runs block if condition true
- else → runs if condition false
- else if → adds more conditions
- nested if → for dependent checks
- ternary ? : → shorthand for simple if/else
- logical operators → combine or reverse conditions:
    && (AND)  → both true
    || (OR)   → at least one true
    !  (NOT)  → reverse condition

Always use braces { } for clarity.
*/