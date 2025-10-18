// Example: Interfaces in Java

// Define an interface
interface Animal {
    public void animalSound(); // Interface method (no body)
    public void sleep();       // Interface method (no body)
}

// Pig class implements the Animal interface
class Pig implements Animal {
    public void animalSound() {
        System.out.println("The pig says: wee wee");
    }

    public void sleep() {
        System.out.println("Zzz");
    }
}

class Main {
    public static void main(String[] args) {
        Pig myPig = new Pig();  // Create a Pig object
        myPig.animalSound();
        myPig.sleep();
    }
}

/*
Notes:
1. Interfaces are 100% abstract (methods have no body).
2. The class that implements an interface must provide bodies for all interface methods.
3. Interface methods are automatically public and abstract.
4. Interface variables are automatically public, static, and final.
5. Interfaces cannot have constructors.
6. Interfaces are useful for achieving abstraction and enforcing a contract across multiple unrelated classes.
*/

/*
Why And When To Use Interfaces?

1) To achieve security - hide certain details and only show the important details of an object (interface).
2) Java does not support "multiple inheritance" (a class can only inherit from one superclass).
However, it can be achieved with interfaces, because the class can implement multiple interfaces.
*/

// Example: Implementing multiple interfaces

interface FirstInterface {
    public void myMethod(); // Interface method
}

interface SecondInterface {
    public void myOtherMethod(); // Interface method
}

class DemoClass implements FirstInterface, SecondInterface {
    public void myMethod() {
        System.out.println("Some text..");
    }

    public void myOtherMethod() {
        System.out.println("Some other text...");
    }
}

class Main2 {
    public static void main(String[] args) {
        DemoClass myObj = new DemoClass();
        myObj.myMethod();
        myObj.myOtherMethod();
    }
}

/*
Explanation:
1. A class can implement multiple interfaces, separated by commas.
2. This allows Java to support multiple inheritance of type (behavior).
3. Using interfaces provides flexibility, modularity, and security by exposing only necessary method definitions.
*/