// Java Break and Continue
// Both are control flow statements used to alter normal loop execution.


// BREAK STATEMENT
// Used to completely exit the loop when a certain condition is met.
for (int i = 0; i < 10; i++) {
    if (i == 4) {
        break;  // exits the loop when i == 4
    }
    System.out.println(i);
}
// Output: 0 1 2 3


// CONTINUE STATEMENT
// Skips the current iteration and continues with the next one.
for (int i = 0; i < 10; i++) {
    if (i == 4) {
        continue;  // skips printing 4
    }
    System.out.println(i);
}
// Output: 0 1 2 3 5 6 7 8 9


// BREAK vs CONTINUE SUMMARY
// break → stops the entire loop
// continue → skips only the current iteration


// COMBINING BREAK AND CONTINUE
// This example skips printing 2 and stops the loop at 4
for (int i = 0; i < 6; i++) {
    if (i == 2) {
        continue;  // skip 2
    }
    if (i == 4) {
        break;      // stop completely
    }
    System.out.println(i);
}
// Output: 0 1 3


// BREAK IN WHILE LOOP
int i = 0;
while (i < 10) {
    System.out.println(i);
    i++;
    if (i == 4) {
        break;  // exits the loop when i == 4
    }
}
// Output: 0 1 2 3


// CONTINUE IN WHILE LOOP
int j = 0;
while (j < 10) {
    if (j == 4) {
        j++;
        continue;  // skips printing 4
    }
    System.out.println(j);
    j++;
}
// Output: 0 1 2 3 5 6 7 8 9


// REAL-LIFE EXAMPLE
// Process a list of numbers:
// - Skip negative values
// - Stop completely if zero is found
int[] numbers = {3, -1, 7, 0, 9};

for (int n : numbers) {
if (n < 0) {
    continue; // skip negative numbers
}
if (n == 0) {
    break; // stop when zero is found
}
System.out.println(n);
}
// Output: 3 7

// Note: The array int[] numbers = {3, -1, 7, 0, 9};
// will be explained further in the Arrays chapter.