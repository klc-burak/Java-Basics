// Example of Polymorphism in Java

// Superclass
class Animal {
    public void animalSound() {
        System.out.println("The animal makes a sound");
    }
}

// Subclass 1
class Pig extends Animal {
    public void animalSound() {
        System.out.println("The pig says: wee wee");
    }
}

// Subclass 2
class Dog extends Animal {
    public void animalSound() {
        System.out.println("The dog says: bow wow");
    }
}

// Main class
class Main {
    public static void main(String[] args) {
        Animal myAnimal = new Animal(); // Create an Animal object
        Animal myPig = new Pig();       // Create a Pig object
        Animal myDog = new Dog();       // Create a Dog object

        // Call the same method on different objects
        myAnimal.animalSound();
        myPig.animalSound();
        myDog.animalSound();
    }
}

/*
Explanation:
- Polymorphism means "many forms".
- It occurs when a superclass reference is used to call a method that has been overridden by a subclass.
- Each subclass provides its own version of the method.

Key Points:
- 'extends' keyword is used to inherit from a superclass.
- The same method name (animalSound) performs different actions depending on the object.
- This allows one interface to be used for different underlying forms (Pig, Dog, etc.).

Why Use Inheritance and Polymorphism?
- Promotes code reusability.
- Simplifies maintenance and scalability.
- Enables flexible and dynamic behavior through method overriding.
*/