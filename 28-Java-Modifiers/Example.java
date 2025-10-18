// Java Modifiers — Access and Non-Access Modifiers Summary with Examples

// Access Modifiers
// These define the visibility or accessibility of classes, methods, constructors, and attributes.

// For CLASSES: public or default (package-private)
// For MEMBERS (attributes, methods, constructors): public, private, protected, or default

// CLASS LEVEL
// public → Accessible by any class
// default (no modifier) → Accessible only within the same package

// MEMBER LEVEL
// public → Accessible from anywhere
// private → Accessible only within the same class
// protected → Accessible within the same package and by subclasses
// default → Accessible within the same package

// Example: Public vs Private
class Person {
    public String name = "John";  // Public - accessible everywhere
    private int age = 30;         // Private - accessible only inside this class

    // Public method to safely access private data
    public int getAge() {
        return age;
    }
}

public class Main {
    public static void main(String[] args) {
        Person p = new Person();
        System.out.println(p.name);      // Works fine
        // System.out.println(p.age);    // Error: age has private access in Person
        System.out.println(p.getAge());  // Access through public getter method
    }
}

// Summary:
// - public: Open access
// - private: Only inside the same class
// - protected: In same package + subclasses
// - default: Only same package


// Non-Access Modifiers
// These define additional behaviors — not access control.
// Common non-access modifiers: final, static, abstract, transient, synchronized, volatile.

// ============================ FINAL ============================
// 'final' means the value or implementation cannot be changed or overridden.
public class Constants {
    final int X = 10;
    final double PI = 3.14;

    public static void main(String[] args) {
        Constants obj = new Constants();
        // obj.X = 50; // Error: cannot assign a value to a final variable
        System.out.println(obj.X); // Output: 10
    }
}

// ============================ STATIC ============================
// 'static' means the member belongs to the class, not an instance.
// Static methods can be called without creating an object.
public class Demo {
    static void staticMethod() {
        System.out.println("Static methods can be called without creating objects");
    }

    public void publicMethod() {
        System.out.println("Public methods must be called by creating objects");
    }

    public static void main(String[] args) {
        staticMethod();          // Works (no object needed)
        // publicMethod();       // Error: must be called using an object

        Demo obj = new Demo();
        obj.publicMethod();      // Works (object created)
    }
}

// ============================ ABSTRACT ============================
// Abstract classes cannot be instantiated.
// Abstract methods have no body — subclasses must define them.
abstract class Human {
    public String fname = "John";
    public int age = 24;
    public abstract void study(); // No body here
}

// Subclass provides the body of the abstract method
class Student extends Human {
    public int graduationYear = 2018;

    public void study() {
        System.out.println("Studying all day long");
    }
}

class AbstractExample {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.fname + " (" + s.age + ") " + s.graduationYear);
        s.study(); // Output: Studying all day long
    }
}

// ============================ Non-Access Modifiers Summary ============================
// CLASS LEVEL:
// - final → Class cannot be inherited
// - abstract → Class cannot be instantiated, must be inherited

// MEMBER LEVEL (attributes & methods):
// - final → Cannot be modified or overridden
// - static → Belongs to class, not instances (shared among all objects)
// - abstract → Declared without body, must be implemented in subclass
// - transient → Skipped during serialization
// - synchronized → Allows only one thread at a time to access a method
// - volatile → Ensures variable value is always read from main memory, not thread cache