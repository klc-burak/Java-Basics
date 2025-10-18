// Java For Loop
// Used when the number of iterations is known in advance.


// Basic for loop
for (int i = 0; i < 5; i++) {
    System.out.println(i);
}
// Output: 0 1 2 3 4
// Statement 1 → runs once before the loop (initialization)
// Statement 2 → condition check before each iteration
// Statement 3 → executed after each iteration


// Print even numbers
for (int i = 0; i <= 10; i = i + 2) {
    System.out.println(i);
}
// Output: 0 2 4 6 8 10


// Sum of numbers (1 to 5)
int sum = 0;
for (int i = 1; i <= 5; i++) {
sum = sum + i;
}
System.out.println("Sum is " + sum);
// Output: Sum is 15


// Countdown
for (int i = 5; i > 0; i--) {
    System.out.println(i);
}
// Output: 5 4 3 2 1


// For loop with false condition
for (int i = 10; i < 5; i++) {
    System.out.println("This will never be printed");
}
// Output: (nothing, condition false from start)


// Nested loops
// Inner loop executes fully for each iteration of the outer loop
for (int i = 1; i <= 2; i++) {
    System.out.println("Outer: " + i);
    for (int j = 1; j <= 3; j++) {
        System.out.println("  Inner: " + j);
    }
}
// Output:
// Outer: 1
//   Inner: 1
//   Inner: 2
//   Inner: 3
// Outer: 2
//   Inner: 1
//   Inner: 2
//   Inner: 3


// Multiplication table (1 to 3)
for (int i = 1; i <= 3; i++) {
    for (int j = 1; j <= 3; j++) {
        System.out.print(i * j + " ");
    }
    System.out.println();
}
// Output:
// 1 2 3
// 2 4 6
// 3 6 9


// For-each loop (array iteration)
String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
for (String car : cars) {
    System.out.println(car);
}
// Output: Volvo BMW Ford Mazda

int[] numbers = {10, 20, 30, 40};
for (int num : numbers) {
    System.out.println(num);
}
// Output: 10 20 30 40


// Real-life examples

// Count by tens
for (int i = 0; i <= 100; i += 10) {
    System.out.println(i);
}
// Output: 0 10 20 30 40 50 60 70 80 90 100


// Print even numbers
for (int i = 0; i <= 10; i = i + 2) {
    System.out.println(i);
}
// Output: 0 2 4 6 8 10


// Multiplication table of 2
int number = 2;
for (int i = 1; i <= 10; i++) {
    System.out.println(number + " x " + i + " = " + (number * i));
}
// Output:
// 2 x 1 = 2
// 2 x 2 = 4
// ...
// 2 x 10 = 20


// Theater seats
for (int seat = 1; seat <= 5; seat++) {
    System.out.println("Seat number: " + seat);
}
// Output: Seat number: 1 ... Seat number: 5


// Factorial of a number
int n = 5;
int fact = 1;
for (int i = 1; i <= n; i++) {
    fact *= i;
}
System.out.println("Factorial of " + n + " is " + fact);
// Output: Factorial of 5 is 120