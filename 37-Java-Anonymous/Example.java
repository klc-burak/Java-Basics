// Example 1: Anonymous Class Extending Another Class
class Animal {
    public void makeSound() {
        System.out.println("Animal sound");
    }
}

public class Main {
    public static void main(String[] args) {
        // Anonymous class that overrides makeSound()
        Animal myAnimal = new Animal() {
            public void makeSound() {
                System.out.println("Woof woof");
            }
        }; // <-- semicolon ends the object creation line

        myAnimal.makeSound(); // Output: Woof woof
    }
}

/*
Explanation:
1. The anonymous class does not have a name.
2. It extends the Animal class and overrides the makeSound() method.
3. It is created and used immediately.
4. It is perfect for one-time customization of behavior without creating a new named subclass.
*/


// Example 2: Anonymous Class Implementing an Interface
interface Greeting {
    void sayHello();
}

class Example2 {
    public static void main(String[] args) {
        // Anonymous class that implements Greeting interface
        Greeting greet = new Greeting() {
            public void sayHello() {
                System.out.println("Hello, World!");
            }
        };

        greet.sayHello(); // Output: Hello, World!
    }
}

/*
Explanation:
1. The anonymous class implements the Greeting interface on the fly.
2. The method sayHello() is defined directly inside the anonymous class.
3. Ideal for quick, one-time interface implementations.
*/


/*
When to Use Anonymous Classes:
- To override a method quickly without creating a new subclass.
- To implement an interface briefly, especially for short-lived tasks (e.g., event listeners, callbacks).
- When you only need the class once in your code and don’t plan to reuse it.

Note:
- Anonymous classes cannot have constructors.
- They are usually used with abstract classes or interfaces.
- They make your code concise but can reduce readability if overused.
*/