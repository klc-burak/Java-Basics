// Java Recursion
// Recursion is when a method calls itself to solve a problem by breaking it into smaller problems.


// EXAMPLE 1: Sum numbers from 1 to 10 using recursion
public class Main {
    public static int sum(int k) {
        if (k > 0) {
            return k + sum(k - 1); // Recursive call
        } else {
            return 0; // Halting condition
        }
    }

    public static void main(String[] args) {
        int result = sum(10);
        System.out.println(result);
    }
}
// Output: 55
// → sum(10) = 10 + sum(9) ... sum(0) = 0


// EXAMPLE 2: Sum numbers from start to end using recursion
public class Main {
    public static int sum(int start, int end) {
        if (end > start) {
            return end + sum(start, end - 1); // Recursive call
        } else {
            return end; // Halting condition
        }
    }

    public static void main(String[] args) {
        int result = sum(5, 10);
        System.out.println(result);
    }
}
// Output: 45
// → sum(5,10) = 10+9+8+7+6+5


// EXAMPLE 3: Countdown using recursion
public class Main {
    static void countdown(int n) {
        if (n > 0) {
            System.out.print(n + " ");
            countdown(n - 1); // Recursive call
        }
    }

    public static void main(String[] args) {
        countdown(5);
    }
}
// Output: 5 4 3 2 1
// → Calls itself with n-1 until n = 0


// EXAMPLE 4: Calculate factorial using recursion
public class Main {
    static int factorial(int n) {
        if (n > 1) {
            return n * factorial(n - 1); // Recursive call
        } else {
            return 1; // Halting condition
        }
    }

    public static void main(String[] args) {
        System.out.println("Factorial of 5 is " + factorial(5));
    }
}
// Output: Factorial of 5 is 120
// → factorial(5) = 5*4*3*2*1