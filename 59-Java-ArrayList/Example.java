/*
Java ArrayList

An ArrayList is a resizable array that is part of the java.util package and implements the List interface.
Unlike regular arrays, its size can grow or shrink dynamically — elements can be added or removed anytime.

------------------------------------------------------------
Create an ArrayList
------------------------------------------------------------
To use an ArrayList, first import it from java.util.

Example:
import java.util.ArrayList; // Import the ArrayList class

ArrayList<String> cars = new ArrayList<String>(); // Create an ArrayList object
Now you can use methods like add(), get(), set(), and remove() to manage your list.

------------------------------------------------------------
Add Elements
------------------------------------------------------------
Use add() to insert elements.
*/

import java.util.ArrayList;

public class Main1 {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");
        System.out.println(cars);
    }
}

/*
You can also add elements at a specific index:
*/

import java.util.ArrayList;

public class Main2 {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add(0, "Mazda"); // Insert element at index 0
        System.out.println(cars);
    }
}

/*
------------------------------------------------------------
Access, Change, and Remove Elements
------------------------------------------------------------
Use get(index) → Access element by index
Use set(index, value) → Change an element
Use remove(index) → Remove an element
Use clear() → Remove all elements
Use size() → Get number of elements
*/

import java.util.ArrayList;

public class Main3 {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");

        System.out.println(cars.get(0));  // Access first element
        cars.set(0, "Opel");              // Change first element
        cars.remove(1);                   // Remove element at index 1
        System.out.println(cars.size());  // Get size
        System.out.println(cars);
    }
}

/*
------------------------------------------------------------
Loop Through an ArrayList
------------------------------------------------------------
You can loop through an ArrayList using a for loop or a for-each loop.
*/

import java.util.ArrayList;

public class Main4 {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        // Using a regular for loop
        for (int i = 0; i < cars.size(); i++) {
            System.out.println(cars.get(i));
        }

        // Using a for-each loop
        for (String car : cars) {
            System.out.println(car);
        }
    }
}

/*
------------------------------------------------------------
ArrayList with Other Data Types
------------------------------------------------------------
All elements in an ArrayList are objects.
For primitive types, use wrapper classes:
Integer (int), Double (double), Character (char), Boolean (boolean)
*/

import java.util.ArrayList;

public class Main5 {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(10);
        numbers.add(15);
        numbers.add(20);
        numbers.add(25);

        for (int num : numbers) {
            System.out.println(num);
        }
    }
}

/*
------------------------------------------------------------
Sort an ArrayList
------------------------------------------------------------
Use Collections.sort() to sort ArrayLists alphabetically or numerically.
*/

import java.util.ArrayList;
import java.util.Collections;

public class Main6 {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        Collections.sort(cars); // Sort alphabetically
        for (String car : cars) {
            System.out.println(car);
        }
    }
}

/*
Example with numbers:
*/

import java.util.ArrayList;
import java.util.Collections;

public class Main7 {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(33);
        numbers.add(15);
        numbers.add(20);
        numbers.add(34);
        numbers.add(8);
        numbers.add(12);

        Collections.sort(numbers); // Sort numerically
        for (int num : numbers) {
            System.out.println(num);
        }
    }
}

/*
------------------------------------------------------------
The var Keyword (Java 10+)
------------------------------------------------------------
Instead of writing the type twice, you can use var for shorter syntax:
*/

import java.util.ArrayList;

public class Main8 {
    public static void main(String[] args) {
        // Without var
        ArrayList<String> cars = new ArrayList<String>();

        // With var (Java 10+)
        var moreCars = new ArrayList<String>();

        cars.add("Volvo");
        moreCars.add("Tesla");
    }
}

/*
------------------------------------------------------------
Using the List Interface
------------------------------------------------------------
It is common to declare the variable as a List (interface)
while assigning an ArrayList (implementation).
This makes your code more flexible.
*/

import java.util.List;
import java.util.ArrayList;

public class Main9 {
    public static void main(String[] args) {
        List<String> cars = new ArrayList<>();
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
- ArrayList is a resizable, ordered collection.
- Allows duplicates.
- Provides methods: add(), get(), set(), remove(), size().
- Can store objects of any type (using wrapper classes for primitives).
- Easily sortable with Collections.sort().
- Can be declared as List for flexibility.
*/
