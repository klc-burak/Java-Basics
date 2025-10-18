// Example 1: Using super to call a parent method
class Animal {
    public void animalSound() {
        System.out.println("The animal makes a sound");
    }
}

class Dog extends Animal {
    public void animalSound() {
        super.animalSound(); // Call parent method
        System.out.println("The dog says: bow wow");
    }
}

public class Example {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.animalSound();
    }
}

/*
Output:
The animal makes a sound
The dog says: bow wow

Explanation:
- The 'super' keyword calls the parent version of animalSound().
- Useful when the child class overrides a method but still needs the parent's behavior.
*/


// Example 2: Using super to access a parent attribute
class AnimalType {
    String type = "Animal";
}

class DogType extends AnimalType {
    String type = "Dog";

    public void printType() {
        System.out.println(super.type); // Access parent attribute
    }
}

class Example2 {
    public static void main(String[] args) {
        DogType myDog = new DogType();
        myDog.printType();
    }
}

/*
Output:
Animal

Explanation:
- Both classes have a variable named 'type'.
- 'super.type' accesses the parent version, while 'type' accesses the child version.
*/


// Example 3: Using super() to call a parent constructor
class AnimalConstructor {
    AnimalConstructor() {
        System.out.println("Animal is created");
    }
}

class DogConstructor extends AnimalConstructor {
    DogConstructor() {
        super(); // Call parent constructor
        System.out.println("Dog is created");
    }
}

class Example3 {
    public static void main(String[] args) {
        DogConstructor myDog = new DogConstructor();
    }
}

/*
Output:
Animal is created
Dog is created

Explanation:
- 'super()' calls the constructor of the parent class.
- It must be the first statement in the child constructor.
- This promotes code reuse and ensures parent initialization happens first.
*/