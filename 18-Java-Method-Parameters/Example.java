// Java Method Parameters and Return Values
// Information can be passed to methods as parameters.
// Parameters act like variables inside the method and are defined within parentheses after the method name.


// SINGLE PARAMETER EXAMPLE
public class Main {
    static void myMethod(String fname) {
        System.out.println(fname + " Refsnes");
    }

    public static void main(String[] args) {
        myMethod("Liam");
        myMethod("Jenny");
        myMethod("Anja");
    }
}
// Output:
// Liam Refsnes
// Jenny Refsnes
// Anja Refsnes
// → "fname" is the parameter, while "Liam", "Jenny", and "Anja" are arguments.


// MULTIPLE PARAMETERS EXAMPLE
public class Main {
    static void myMethod(String fname, int age) {
        System.out.println(fname + " is " + age);
    }

    public static void main(String[] args) {
        myMethod("Liam", 5);
        myMethod("Jenny", 8);
        myMethod("Anja", 31);
    }
}
// Output:
// Liam is 5
// Jenny is 8
// Anja is 31
// Note: The order and number of arguments must match the parameters.


// METHOD WITH IF...ELSE
public class Main {
    static void checkAge(int age) {
        if (age < 18) {
            System.out.println("Access denied - You are not old enough!");
        } else {
            System.out.println("Access granted - You are old enough!");
        }
    }

    public static void main(String[] args) {
        checkAge(20); // Call method with argument 20
    }
}
// Output: Access granted - You are old enough!


// RETURN VALUES
// Use a primitive data type (e.g., int, double) instead of void to return a value.

public class Main {
    static int myMethod(int x) {
        return 5 + x;
    }

    public static void main(String[] args) {
        System.out.println(myMethod(3));
    }
}
// Output: 8 (5 + 3)


// RETURNING THE SUM OF TWO PARAMETERS
public class Main {
    static int myMethod(int x, int y) {
        return x + y;
    }

    public static void main(String[] args) {
        System.out.println(myMethod(5, 3));
    }
}
// Output: 8 (5 + 3)


// STORING RETURN VALUE IN A VARIABLE (Recommended)
public class Main {
    static int myMethod(int x, int y) {
        return x + y;
    }

    public static void main(String[] args) {
        int z = myMethod(5, 3);
        System.out.println(z);
    }
}
// Output: 8 (5 + 3)


// PRACTICAL EXAMPLE — “Double Game”
public class Main {
    static int doubleGame(int x) {
        return x * 2;
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Double of " + i + " is " + doubleGame(i));
        }
    }
}
// Output:
// Double of 1 is 2
// Double of 2 is 4
// Double of 3 is 6
// Double of 4 is 8
// Double of 5 is 10