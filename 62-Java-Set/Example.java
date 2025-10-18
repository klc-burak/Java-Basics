// Java Set
// The Set interface is part of the Java Collections Framework and stores unique elements only.
// It does not allow duplicates and usually does not preserve the order of insertion.

// ============================
// Common Set Implementations
// ============================
// 1. HashSet – fast, unordered
// 2. LinkedHashSet – maintains insertion order
// 3. TreeSet – keeps elements sorted (ascending by default)

// ============================
// Example 1: Basic HashSet Usage
// ============================
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> cars = new HashSet<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW"); // Duplicate, ignored automatically

        System.out.println(cars); // Output order may differ
        System.out.println("Size: " + cars.size()); // Unique count only
        System.out.println("Contains Ford? " + cars.contains("Ford")); // true

        cars.remove("Volvo");
        System.out.println("After removal: " + cars);

        cars.clear();
        System.out.println("After clear: " + cars);
    }
}

// ============================
// Example 2: LinkedHashSet – preserves insertion order
// ============================
import java.util.LinkedHashSet;

public class Main {
    public static void main(String[] args) {
        LinkedHashSet<String> fruits = new LinkedHashSet<String>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");

        System.out.println(fruits); // Output: [Apple, Banana, Cherry]
    }
}

// ============================
// Example 3: TreeSet – sorts elements automatically
// ============================
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<Integer>();
        numbers.add(5);
        numbers.add(1);
        numbers.add(9);
        numbers.add(3);

        System.out.println(numbers); // Output: [1, 3, 5, 9] – sorted automatically
    }
}

// ============================
// Summary Notes:
// ============================
// - Set ensures all elements are unique.
// - Use HashSet for fast lookup and performance.
// - Use LinkedHashSet if you need insertion order preserved.
// - Use TreeSet if you need elements automatically sorted.
// - Common methods: add(), remove(), contains(), size(), clear().
// - No indexing (unlike List) – you cannot access by position.
// - Ideal for filtering duplicates or ensuring unique data in collections.