// Java LinkedHashSet
// A LinkedHashSet stores unique elements and remembers the order they were added.
// Part of java.util package and implements the Set interface.
// Use LinkedHashSet when you want a set that preserves insertion order.

// ============================
// Example 1: Create and Add Elements
// ============================
import java.util.LinkedHashSet;

public class Main {
    public static void main(String[] args) {
        LinkedHashSet<String> cars = new LinkedHashSet<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW"); // Duplicate - ignored
        cars.add("Mazda");

        System.out.println(cars); // Output: [Volvo, BMW, Ford, Mazda]
    }
}

// Notes:
// - Duplicates are ignored.
// - Elements preserve the insertion order.

// ============================
// Example 2: Check, Remove, Clear, and Size
// ============================
import java.util.LinkedHashSet;

public class Main {
    public static void main(String[] args) {
        LinkedHashSet<String> cars = new LinkedHashSet<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        System.out.println("Contains Mazda? " + cars.contains("Mazda")); // true

        cars.remove("Volvo");
        System.out.println("After removing Volvo: " + cars);

        System.out.println("Number of elements: " + cars.size()); // Unique elements

        cars.clear();
        System.out.println("After clear: " + cars);
    }
}

// ============================
// Example 3: Loop Through a LinkedHashSet
// ============================
import java.util.LinkedHashSet;

public class Main {
    public static void main(String[] args) {
        LinkedHashSet<String> cars = new LinkedHashSet<>();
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
// Notes: HashSet vs LinkedHashSet
// ============================
// Feature       HashSet           LinkedHashSet
// Order         No guaranteed     Insertion order preserved
// Duplicates    Not allowed       Not allowed
// Performance   Faster            Slightly slower (order tracking)

// Tip: Use HashSet for speed, LinkedHashSet when order matters.

// ============================
// Example 4: Using var (Java 10+)
// ============================
// Without var
LinkedHashSet<String> cars = new LinkedHashSet<String>();

// With var (type inferred automatically)
var cars = new LinkedHashSet<String>();

// ============================
// Example 5: Using Set Interface
// ============================
import java.util.Set;
import java.util.LinkedHashSet;

public class Main {
    public static void main(String[] args) {
        Set<String> cars = new LinkedHashSet<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");

        System.out.println(cars);
    }
}

// Notes:
// - Variable declared as Set but stores LinkedHashSet object.
// - Provides flexibility to change implementation later.