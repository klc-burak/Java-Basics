/*
Java List Interface

The List interface is part of the Java Collections Framework and represents an ordered collection of elements.
You can access elements by their index, add duplicates, and maintain insertion order.

Since List is an interface, you cannot create a List object directly.
Instead, you use a class that implements the List interface, such as:

- ArrayList → behaves like a resizable array with fast random access
- LinkedList → behaves like a sequence of nodes that allows fast insertions and deletions

Tip:
Use List when order matters, duplicates are allowed, and you want to access elements by index.

Common List Methods:
- add()     → Adds an element to the end of the list
- get()     → Returns the element at a specified position
- set()     → Replaces the element at a specified position
- remove()  → Removes the element at a specified position
- size()    → Returns the number of elements in the list

List vs. Array:
- Array → Fixed size, faster for raw data, not part of the Collections Framework
- List  → Dynamic size, more flexible and feature-rich, part of the Collections Framework

Example 1: Using ArrayList
*/

import java.util.ArrayList;
import java.util.List;

public class Example {
    public static void main(String[] args) {
        // Create a List using ArrayList
        List<String> fruits = new ArrayList<String>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Banana"); // Duplicate allowed

        // Access elements by index
        System.out.println("First element: " + fruits.get(0));

        // Modify an element
        fruits.set(1, "Mango");

        // Remove an element
        fruits.remove(2);

        // Display the list
        System.out.println("List contents: " + fruits);
        System.out.println("List size: " + fruits.size());
    }
}

/*
Example 2: Using LinkedList
*/

import java.util.LinkedList;
import java.util.List;

public class Example2 {
    public static void main(String[] args) {
        // Create a List using LinkedList
        List<String> animals = new LinkedList<String>();
        animals.add("Dog");
        animals.add("Cat");
        animals.add("Rabbit");

        // Access elements
        System.out.println("Second element: " + animals.get(1));

        // Add and remove elements
        animals.add("Horse");
        animals.remove("Cat");

        // Display all elements
        System.out.println("Animal list: " + animals);
    }
}