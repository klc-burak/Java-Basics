// Java Scope
// Scope defines where variables can be accessed within your program.


// METHOD SCOPE
// Variables declared inside a method are accessible only within that method,
// and only after the line where they are declared.
public class Main {
    public static void main(String[] args) {

        // Code here CANNOT use x
        int x = 100;
        // Code here CAN use x
        System.out.println(x);
    }
}
// Output: 100
// → Variable x exists only inside the main() method.


// BLOCK SCOPE
// Variables declared inside a block { } can only be used within that block.
public class Main {
    public static void main(String[] args) {

        // Code here CANNOT use x
        {   // This is a block
            int x = 100;
            System.out.println(x); // Code here CAN use x
        }
        // Code here CANNOT use x
    }
}
// Output: 100
// → The variable x is destroyed after the block ends.


// LOOP SCOPE
// Variables declared inside a loop only exist within that loop.
public class Main {
    public static void main(String[] args) {

        for (int i = 0; i < 5; i++) {
            System.out.println(i); // i is accessible here
        }

        // i is NOT accessible here
        // System.out.println(i); // This would cause an error
    }
}
// Output:
// 0
// 1
// 2
// 3
// 4
// → The variable i exists only within the for loop block.


// WHY IT MATTERS
// You can reuse the same variable name in different loops safely.
public class Main {
    public static void main(String[] args) {

        for (int i = 0; i < 3; i++) {
            System.out.println("Loop 1: " + i);
        }

        for (int i = 0; i < 2; i++) {
            System.out.println("Loop 2: " + i);
        }
    }
}
// Output:
// Loop 1: 0
// Loop 1: 1
// Loop 1: 2
// Loop 2: 0
// Loop 2: 1
// → Each for loop creates its own separate variable i.


// CLASS SCOPE
// Variables declared inside a class but outside any method are called fields (or class variables).
// These can be accessed by all methods in the same class.
public class Main {
    int x = 5; // Class variable (field)

    public static void main(String[] args) {
        Main myObj = new Main();
        System.out.println(myObj.x); // Accessible here
    }
}
// Output: 5
// → The variable x belongs to the Main class, not a specific method.