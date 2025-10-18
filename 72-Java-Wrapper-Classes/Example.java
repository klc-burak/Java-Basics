// Java Wrapper Classes
// Wrapper classes allow primitive data types (int, boolean, etc.) to be used as objects.
// They are useful when working with Collections (like ArrayList) which only store objects.

// ============================
// Primitive Types and Wrapper Classes
// ============================
// byte      → Byte
// short     → Short
// int       → Integer
// long      → Long
// float     → Float
// double    → Double
// boolean   → Boolean
// char      → Character

// ============================
// Example: Wrapper Classes in Collections
// ============================
// ArrayList<int> myNumbers = new ArrayList<int>();     // Invalid
// ArrayList<Integer> myNumbers = new ArrayList<Integer>(); // Valid

// ============================
// Example 1: Creating Wrapper Objects
// ============================
public class WrapperExample1 {
    public static void main(String[] args) {
        Integer myInt = 5;
        Double myDouble = 5.99;
        Character myChar = 'A';
        System.out.println(myInt);
        System.out.println(myDouble);
        System.out.println(myChar);
    }
}

// ============================
// Example 2: Getting Values from Wrapper Objects
// ============================
// Each wrapper class provides methods like intValue(), doubleValue(), charValue(), etc.
public class WrapperExample2 {
    public static void main(String[] args) {
        Integer myInt = 5;
        Double myDouble = 5.99;
        Character myChar = 'A';
        System.out.println(myInt.intValue());
        System.out.println(myDouble.doubleValue());
        System.out.println(myChar.charValue());
    }
}

// ============================
// Example 3: Converting Wrapper Object to String
// ============================
// The toString() method converts wrapper objects to strings.
public class WrapperExample3 {
    public static void main(String[] args) {
        Integer myInt = 100;
        String myString = myInt.toString();
        System.out.println(myString.length()); // Output: 3
    }
}

// ============================
// Summary Notes
// ============================
// - Wrapper classes "wrap" primitive values into objects.
// - Needed when working with Java Collections or generic types.
// - Provide useful methods: intValue(), doubleValue(), charValue(), toString(), etc.
// - Wrapper classes are immutable — once created, their value cannot change.
// - Autoboxing: automatic conversion from primitive → wrapper (e.g., int → Integer).
// - Unboxing: automatic conversion from wrapper → primitive (e.g., Integer → int).