// Java HashSet
// A HashSet is a collection that stores unique elements only (no duplicates).
// It is part of the java.util package and implements the Set interface.

// ============================
// Example 1: Create and Add Elements
// ============================
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> cars = new HashSet<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW"); // Duplicate - ignored
        cars.add("Mazda");

        System.out.println(cars); // Output order may vary
    }
}

// Note:
// Even though "BMW" is added twice, it appears only once because sets do not allow duplicates.

// ============================
// Example 2: Check, Remove, Clear, and Size
// ============================
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> cars = new HashSet<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        System.out.println("Contains Mazda? " + cars.contains("Mazda")); // true

        cars.remove("Volvo");
        System.out.println("After removing Volvo: " + cars);

        System.out.println("Number of elements: " + cars.size()); // Count of unique elements

        cars.clear();
        System.out.println("After clear: " + cars);
    }
}

// ============================
// Example 3: Loop Through a HashSet
// ============================
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> cars = new HashSet<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        for (String car : cars) {
            System.out.println(car);
        }
    }
}

// ============================
// Example 4: HashSet with Integer Objects
// ============================
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<Integer> numbers = new HashSet<Integer>();

        numbers.add(4);
        numbers.add(7);
        numbers.add(8);

        for (int i = 1; i <= 10; i++) {
            if (numbers.contains(i)) {
                System.out.println(i + " was found in the set.");
            } else {
                System.out.println(i + " was not found in the set.");
            }
        }
    }
}

// ============================
// Example 5: Using var (Java 10+)
// ============================
// Without var
HashSet<String> cars = new HashSet<String>();

// With var (type inferred automatically)
var cars = new HashSet<String>();

// ============================
// Example 6: Using Set Interface
// ============================
import java.util.Set;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Set<String> cars = new HashSet<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");

        System.out.println(cars);
    }
}

// ============================
// Summary Notes:
// ============================
// - HashSet ensures all elements are unique.
// - Does not maintain insertion order (use LinkedHashSet if you need that).
// - Common methods: add(), remove(), contains(), clear(), size().
// - Ideal for when you need fast lookups and no duplicates.
// - For sorted sets, use TreeSet (next topic).