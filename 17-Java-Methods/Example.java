// Java Methods
// A method is a block of code that only runs when it is called.
// You can pass data into methods using parameters.
// Methods are used to perform specific actions and are also known as functions.
// Benefit: Code reusability – define once, use many times.


// CREATE A METHOD
// A method must be inside a class.
// Syntax:
// static void methodName() {
//     // code to be executed
// }

public class Main {
    static void myMethod() {
        // code to be executed
    }
}


// EXPLANATION
// myMethod() → the name of the method.
// static → belongs to the class, not to an object instance.
// void → means the method does not return any value.


// CALL A METHOD
// To call a method: write its name followed by parentheses and a semicolon.
public class Main {
    static void myMethod() {
        System.out.println("I just got executed!");
    }

    public static void main(String[] args) {
        myMethod(); // Calling the method
    }
}
// Output: I just got executed!


// CALL A METHOD MULTIPLE TIMES
public class Main {
    static void myMethod() {
        System.out.println("I just got executed!");
    }

    public static void main(String[] args) {
        myMethod();
        myMethod();
        myMethod();
    }
}
// Output:
// I just got executed!
// I just got executed!
// I just got executed!