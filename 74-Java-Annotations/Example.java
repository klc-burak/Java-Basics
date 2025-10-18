// Java Annotations
// ----------------
// Annotations in Java are special metadata tags that start with @.
// They provide information to the compiler or other tools, without changing how the code runs.
// Common use cases include documentation, code analysis, and compiler checks.

// ==============================
// Built-in Annotations Overview
// ==============================
//
// @Override          → Indicates that a method overrides a superclass method.
// @Deprecated        → Marks a method or class as outdated or discouraged from use.
// @SuppressWarnings  → Tells the compiler to ignore specific warnings.

// ========================================
// Example 1: @Override Annotation
// ========================================
// This annotation ensures that a method truly overrides one from the superclass.
// If there is a typo in the method name or signature, the compiler will throw an error.

class Animal {
    void makeSound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() { // Correct override
        System.out.println("Woof!");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal myDog = new Dog();
        myDog.makeSound(); // Output: Woof!
    }
}

// ========================================
// Example 2: Mistyped Method (Override Error)
// ========================================
// Demonstrates how @Override prevents silent mistakes.

class Animal2 {
    void makeSound() {
        System.out.println("Animal sound");
    }
}

class Dog2 extends Animal2 {
    @Override
    void makesound() { // Typo here — method name doesn't match superclass method
        System.out.println("Woof!");
    }
}

// The compiler will produce an error:
// "method does not override or implement a method from a supertype"

// ========================================
// Example 3: @Deprecated Annotation
// ========================================
// Marks a method or class as outdated.
// It will still run, but the compiler or IDE will show a warning.

class DeprecatedExample {
    @Deprecated
    static void oldMethod() {
        System.out.println("This method is outdated.");
    }

    public static void main(String[] args) {
        oldMethod(); // Warning: oldMethod() is deprecated
    }
}

// Typical compiler message:
// warning: [deprecation] oldMethod() in DeprecatedExample has been deprecated

// ========================================
// Example 4: @SuppressWarnings Annotation
// ========================================
// This annotation suppresses specific compiler warnings.

import java.util.ArrayList;

class SuppressExample {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        ArrayList cars = new ArrayList(); // Raw type — normally causes a warning
        cars.add("Volvo");
        System.out.println(cars); // Output: [Volvo]
    }
}

// Instead of suppressing warnings, a better and type-safe way is:
class FixedExample {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<>(); // Generic type parameter used
        cars.add("Volvo");
        System.out.println(cars); // Output: [Volvo]
    }
}

// ========================================
// Summary
// ========================================
// - @Override ensures method overriding correctness.
// - @Deprecated warns developers about outdated code.
// - @SuppressWarnings silences specific compiler warnings (use cautiously).
// Annotations improve code safety, readability, and maintainability.