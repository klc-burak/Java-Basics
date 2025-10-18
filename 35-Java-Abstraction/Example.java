// Example: Abstract Classes and Methods in Java

// Abstract class
abstract class Animal {
    // Abstract method (no body)
    public abstract void animalSound();

    // Regular method
    public void sleep() {
        System.out.println("Zzz");
    }
}

// Subclass (inherits from Animal)
class Pig extends Animal {
    // Must provide a body for the abstract method
    public void animalSound() {
        System.out.println("The pig says: wee wee");
    }
}

class Main {
    public static void main(String[] args) {
        Pig myPig = new Pig(); // Create a Pig object (cannot create Animal object)
        myPig.animalSound();   // Calls the implemented abstract method
        myPig.sleep();         // Calls the regular method from abstract class
    }
}

/*
Explanation:
1. Abstract class Animal contains both an abstract method (animalSound) and a regular method (sleep).
2. You cannot create an object of Animal directly.
3. Pig class extends Animal and provides the body for the abstract method.
4. Using abstraction hides the implementation details of Animal from the user and only exposes essential behavior.
5. Abstract classes are useful for defining a common template for multiple subclasses while enforcing method implementation.
*/