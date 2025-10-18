// Java TreeSet
// A TreeSet is a collection that stores unique elements in sorted order.
// Part of java.util package and implements the Set interface.
// Unlike HashSet, TreeSet keeps elements sorted automatically.

// ============================
// Example 1: Create and Add Elements
// ============================
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        TreeSet<String> cars = new TreeSet<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW"); // Duplicate - ignored
        cars.add("Mazda");

        System.out.println(cars); // Output: [BMW, Ford, Mazda, Volvo]
    }
}

// Notes:
// - Duplicates are ignored.
// - Elements are automatically sorted in natural order.

// ============================
// Example 2: Check, Remove, Clear, and Size
// ============================
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        TreeSet<String> cars = new TreeSet<>();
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
// Example 3: Loop Through a TreeSet
// ============================
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        TreeSet<String> cars = new TreeSet<>();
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
// Example 4: TreeSet with Numbers
// ============================
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>();
        numbers.add(40);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        for (int n : numbers) {
            System.out.println(n);
        }
        // Output: 10, 20, 30, 40
    }
}

// ============================
// Notes: HashSet vs TreeSet
// ============================
// Feature       HashSet           TreeSet
// Order         No guaranteed     Sorted (natural order)
// Duplicates    Not allowed       Not allowed
// Performance   Faster (no sort)  Slower (sorting overhead)

// Tip: Use HashSet for speed, TreeSet for sorted elements

// ============================
// Example 5: Using var (Java 10+)
// ============================
// Without var
TreeSet<String> cars = new TreeSet<String>();

// With var (type inferred automatically)
var cars = new TreeSet<String>();

// ============================
// Example 6: Using Set Interface
// ============================
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Set<String> cars = new TreeSet<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");

        System.out.println(cars);
    }
}

// Notes:
// - Variable declared as Set but stores TreeSet object.
// - Provides flexibility to change the implementation later.