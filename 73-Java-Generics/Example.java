// Java Generics
// Generics allow you to create classes, interfaces, and methods that can work with any data type.
// This provides type safety, reusability, and cleaner code.

// =====================================
// Why Use Generics?
// =====================================
// 1. Code Reusability – Write one class or method that works with any type.
// 2. Type Safety – Catch errors at compile time.
// 3. Cleaner Code – Avoid type casting.

// =====================================
// Example 1: Generic Class
// =====================================

class Box<T> {        // 'T' is a placeholder for a data type
    T value;          // Generic field

    void set(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}

public class GenericClassExample {
    public static void main(String[] args) {
        // Box for String
        Box<String> stringBox = new Box<>();
        stringBox.set("Hello");
        System.out.println("String Value: " + stringBox.get());

        // Box for Integer
        Box<Integer> intBox = new Box<>();
        intBox.set(50);
        System.out.println("Integer Value: " + intBox.get());
    }
}

// Explanation:
// - T is a type parameter.
// - When creating Box<String>, T becomes String.
// - When creating Box<Integer>, T becomes Integer.
// - One class works for multiple data types without code duplication.

// =====================================
// Example 2: Generic Method
// =====================================

public class GenericMethodExample {
    // Generic method that works with any type
    public static <T> void printArray(T[] array) {
        for (T item : array) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        String[] names = {"Jenny", "Liam"};
        Integer[] numbers = {1, 2, 3};

        printArray(names);
        printArray(numbers);
    }
}

// Explanation:
// - <T> before return type defines a generic method.
// - Java determines the type automatically when calling the method.
// - No need to overload for different data types.

// =====================================
// Example 3: Bounded Type (extends)
// =====================================
// You can restrict a generic type to only certain classes or subclasses.

class Stats<T extends Number> { // Restrict T to subclasses of Number
    T[] nums;

    Stats(T[] nums) {
        this.nums = nums;
    }

    double average() {
        double sum = 0;
        for (T num : nums) {
            sum += num.doubleValue(); // Convert to double for calculation
        }
        return sum / nums.length;
    }
}

public class BoundedTypeExample {
    public static void main(String[] args) {
        Integer[] intNums = {10, 20, 30, 40};
        Stats<Integer> intStats = new Stats<>(intNums);
        System.out.println("Integer Average: " + intStats.average());

        Double[] doubleNums = {1.5, 2.5, 3.5};
        Stats<Double> doubleStats = new Stats<>(doubleNums);
        System.out.println("Double Average: " + doubleStats.average());
    }
}

// Explanation:
// - <T extends Number> restricts T to numeric types (Integer, Double, Float, etc.).
// - doubleValue() ensures correct arithmetic calculations.
// - Provides flexibility while maintaining type safety.

// =====================================
// Example 4: Generics in Collections
// =====================================

import java.util.ArrayList;

public class GenericCollectionExample {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");

        String fruit = fruits.get(0); // No casting needed
        System.out.println("First Fruit: " + fruit);
    }
}

// =====================================
// Summary
// =====================================
// Generics make code reusable, type-safe, and cleaner.
// Use <T> as a placeholder for a type.
// Generics can be used in classes, methods, and interfaces.
// Use bounded types (e.g., <T extends Number>) to restrict allowed data types.
// Collections in Java (like ArrayList, HashMap) are generic by design.