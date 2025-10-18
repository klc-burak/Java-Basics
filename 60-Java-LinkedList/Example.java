/*
Java LinkedList

A LinkedList in Java is a part of the java.util package and implements the List interface, just like ArrayList.
It can store multiple elements of the same type, maintain insertion order, and allow duplicates.

Example:
*/

import java.util.LinkedList;

public class Main1 {
    public static void main(String[] args) {
        LinkedList<String> cars = new LinkedList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");
        System.out.println(cars);
    }
}

/*
------------------------------------------------------------
ArrayList vs. LinkedList
------------------------------------------------------------
Both ArrayList and LinkedList implement the List interface, so they share most of the same methods:
add(), get(), set(), remove(), clear(), etc.

However, they work differently internally:

ArrayList:
- Uses a dynamic array.
- When full, creates a bigger array and copies old data.
- Fast for random access (getting an element by index).
- Slower for insertions/removals (especially in the middle).

LinkedList:
- Uses "nodes" (containers) that are linked together.
- Each node knows the one before and after it.
- Fast for insertions/removals.
- Slower for random access (you must traverse the list to reach elements).

------------------------------------------------------------
When To Use
------------------------------------------------------------
Use ArrayList → when you mostly access elements by index (fast lookups).
Use LinkedList → when you frequently add or remove elements (especially from the beginning or middle).
*/

/*
------------------------------------------------------------
LinkedList Methods
------------------------------------------------------------
LinkedList has additional methods that make it more powerful for queue/deque operations.
*/

import java.util.LinkedList;

public class Main2 {
    public static void main(String[] args) {
        LinkedList<String> cars = new LinkedList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        // Add elements at beginning and end
        cars.addFirst("Tesla");
        cars.addLast("Audi");

        // Access first and last elements
        System.out.println("First: " + cars.getFirst());
        System.out.println("Last: " + cars.getLast());

        // Remove first and last elements
        cars.removeFirst();
        cars.removeLast();

        System.out.println(cars);
    }
}

/*
------------------------------------------------------------
The var Keyword (Java 10+)
------------------------------------------------------------
You can use var instead of repeating the type name.
*/

import java.util.LinkedList;

public class Main3 {
    public static void main(String[] args) {
        // Without var
        LinkedList<String> cars = new LinkedList<String>();

        // With var
        var moreCars = new LinkedList<String>();

        cars.add("Volvo");
        moreCars.add("Tesla");
    }
}

/*
------------------------------------------------------------
Using the List Interface
------------------------------------------------------------
You can also declare a LinkedList as a List (the interface) for flexibility.
This way, you can switch between ArrayList or LinkedList later without changing much code.
*/

import java.util.List;
import java.util.LinkedList;

public class Main4 {
    public static void main(String[] args) {
        List<String> cars = new LinkedList<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        System.out.println(cars);
    }
}

/*
------------------------------------------------------------
Summary
------------------------------------------------------------
- LinkedList is part of java.util and implements the List interface.
- Stores elements in linked nodes (not arrays).
- Maintains order and allows duplicates.
- Faster insertions/removals than ArrayList.
- Slower random access than ArrayList.
- Has extra methods: addFirst(), addLast(), removeFirst(), removeLast(), getFirst(), getLast().
- Can be declared using var or List for flexibility.
*/