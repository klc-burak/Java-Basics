// Java Iterator
// Used to loop through collections (ArrayList, HashSet, etc.)
// Part of java.util package. "Iterating" = looping through elements.

// ============================
// Example: Get an Iterator
// ============================
import java.util.ArrayList;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {

        // Create a collection
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        // Get the iterator
        Iterator<String> it = cars.iterator();

        // Print the first item
        System.out.println(it.next());
        // Output: Volvo
    }
}

// ============================
// Loop Through a Collection
// ============================
while(it.hasNext()) {
        System.out.println(it.next());
        }

// ============================
// Remove Items While Iterating
// ============================
        import java.util.ArrayList;
import java.util.Iterator;

public class MainRemove {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(12);
        numbers.add(8);
        numbers.add(2);
        numbers.add(23);

        Iterator<Integer> it = numbers.iterator();

        while(it.hasNext()) {
            Integer i = it.next();
            if(i < 10) {
                it.remove(); // Safely remove items while iterating
            }
        }
        System.out.println(numbers);
        // Output: [12, 23]
    }
}

// ============================
// Notes on Removing
// ============================
// Cannot safely remove items using a standard for-loop or for-each loop
// because the collection's size changes while looping.

// ============================
// Using var with Iterators (Java 10+)
// ============================
// Without var
Iterator<String> it2 = cars.iterator();

// With var
var it3 = cars.iterator();
// var makes the declaration shorter, type inferred from collection

// ============================
// Complete Iterator Methods
// ============================
// - hasNext(): Checks if more elements exist
// - next(): Returns the next element
// - remove(): Removes the last element returned by next()