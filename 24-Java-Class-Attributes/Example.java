// Java Class Attributes

// Class attributes are variables declared inside a class.
// They are also called *fields*.

// Example: A class with two attributes
public class Main {
    int x = 5;
    int y = 3;
}

// ---------------------------------------------
// Accessing Attributes
// You access attributes through an object using dot syntax:
public class AccessExample {
    int x = 5;

    public static void main(String[] args) {
        AccessExample myObj = new AccessExample();
        System.out.println(myObj.x); // Output: 5
    }
}

// ---------------------------------------------
// Modifying Attributes
// You can change the value of an attribute after creating an object:
public class ModifyExample {
    int x;

    public static void main(String[] args) {
        ModifyExample myObj = new ModifyExample();
        myObj.x = 40; // assign new value
        System.out.println(myObj.x); // Output: 40
    }
}

// ---------------------------------------------
// Overriding Default Values
public class OverrideExample {
    int x = 10;

    public static void main(String[] args) {
        OverrideExample myObj = new OverrideExample();
        myObj.x = 25; // overrides the default value
        System.out.println(myObj.x); // Output: 25
    }
}

// ---------------------------------------------
// The final Keyword
// Prevents changing the value of an attribute after it's assigned
public class FinalExample {
    final int x = 10;

    public static void main(String[] args) {
        FinalExample myObj = new FinalExample();
        // myObj.x = 25; // Error: cannot assign a value to a final variable
        System.out.println(myObj.x); // Output: 10
    }
}

// ---------------------------------------------
// Multiple Objects
// Each object has its own copy of attributes
public class MultiObjectExample {
    int x = 5;

    public static void main(String[] args) {
        MultiObjectExample myObj1 = new MultiObjectExample();
        MultiObjectExample myObj2 = new MultiObjectExample();

        myObj2.x = 25;

        System.out.println(myObj1.x); // Output: 5
        System.out.println(myObj2.x); // Output: 25
    }
}

// ---------------------------------------------
// Multiple Attributes
public class Person {
    String fname = "John";
    String lname = "Doe";
    int age = 24;

    public static void main(String[] args) {
        Person myObj = new Person();
        System.out.println("Name: " + myObj.fname + " " + myObj.lname);
        System.out.println("Age: " + myObj.age);
    }
}
// Output:
// Name: John Doe
// Age: 24

// ---------------------------------------------
// Summary:
// - Class attributes = variables inside a class
// - Access them with an object using the dot operator
// - Use 'final' to make them constant
// - Each object has independent copies of attributes