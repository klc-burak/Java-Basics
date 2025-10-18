// Java Loops
// Loops execute a block of code as long as a condition is true.

// WHILE LOOP
int i = 0;
while (i < 5) {
    System.out.println(i);
    i++;
}
// Output: 0 1 2 3 4

// Note: Always update the loop variable (i++) to avoid infinite loops.

// COUNTDOWN EXAMPLE
int countdown = 3;
while (countdown > 0) {
    System.out.println(countdown);
    countdown--;
}
System.out.println("Happy New Year!!");
// Output: 3 2 1 Happy New Year!!

// WHILE LOOP WITH FALSE CONDITION
int j = 10;
while (j < 5) {
    System.out.println("This will never be printed");
    j++;
}
// Output: (no output, condition false from the start)

// DO-WHILE LOOP
int k = 0;
do {
    System.out.println(k);
    k++;
} while (k < 5);
// Output: 0 1 2 3 4

// DO-WHILE LOOP (FALSE CONDITION AT START)
int n = 10;
do {
    System.out.println("i is " + n);
    n++;
} while (n < 5);
// Output: i is 10

// Note: A do/while loop always runs at least once,
// even if the condition is false at the beginning.

// REAL-LIFE EXAMPLE: COUNTDOWN
int countdown2 = 3;
while (countdown2 > 0) {
    System.out.println(countdown2);
    countdown2--;
}
System.out.println("Happy New Year!!");
// Output: 3 2 1 Happy New Year!!

// REAL-LIFE EXAMPLE: YATZY GAME
int dice = 1;
while (dice <= 6) {
    if (dice < 6) {
        System.out.println("No Yatzy.");
    }
    else {
        System.out.println("Yatzy!");
    }
    dice = dice + 1;
}
// Output:
// No Yatzy.
// No Yatzy.
// No Yatzy.
// No Yatzy.
// No Yatzy.
// Yatzy!