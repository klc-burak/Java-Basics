// Java Algorithms
// Algorithms are used to solve problems such as sorting, searching, and iterating through data.
// In Java, most common algorithms are available in the Collections class (java.util package).

// ============================
// Example: Searching
// ============================
import java.util.*;

public class SearchExample {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Liam");
        names.add("Jenny");
        names.add("Kasper");
        names.add("Angie");

        Collections.sort(names); // Must be sorted before binary search
        int index = Collections.binarySearch(names, "Angie");
        System.out.println("Angie is at index: " + index);
    }
}

// ============================
// Example: Sorting
// ============================
import java.util.*;

public class SortExample {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(1);
        numbers.add(7);
        numbers.add(3);
        numbers.add(9);

        Collections.sort(numbers);
        System.out.println(numbers); // [1, 3, 5, 7, 9]
    }
}

// ============================
// Example: Sorting in Reverse Order
// ============================
import java.util.*;

public class ReverseSortExample {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(1);
        numbers.add(7);
        numbers.add(3);
        numbers.add(9);

        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println(numbers); // [9, 7, 5, 3, 1]
    }
}

// ============================
// Example: Iterating with For-Each Loop
// ============================
import java.util.*;

public class ForEachExample {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");

        for (String c : colors) {
            System.out.println(c);
        }
    }
}

// ============================
// Example: Iterating with Iterator
// ============================
import java.util.*;

public class IteratorExample {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");

        Iterator<String> it = colors.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}

// ============================
// Example: Collections.max() and Collections.min()
// ============================
import java.util.*;

public class MinMaxExample {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(1);
        numbers.add(7);
        numbers.add(3);
        numbers.add(9);

        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));
    }
}

// ============================
// Example: Collections.shuffle()
// ============================
import java.util.*;

public class ShuffleExample {
    public static void main(String[] args) {
        ArrayList<String> cards = new ArrayList<>();
        cards.add("Ace");
        cards.add("King");
        cards.add("Queen");
        cards.add("Jack");

        Collections.shuffle(cards);
        System.out.println(cards);
    }
}

// ============================
// Example: Collections.frequency()
// ============================
import java.util.*;

public class FrequencyExample {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Mango");

        int count = Collections.frequency(fruits, "Banana");
        System.out.println("Banana appears: " + count + " times");
    }
}

// ============================
// Example: Collections.swap()
// ============================
import java.util.*;

public class SwapExample {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");

        Collections.swap(fruits, 0, 2); // Swap first and third elements
        System.out.println(fruits); // [Orange, Banana, Apple, Mango]
    }
}

// ============================
// Summary Notes
// ============================
// - Algorithms are problem-solving procedures (sorting, searching, iterating, etc.).
// - Java provides built-in algorithms in the Collections class.
// - Common algorithms: binarySearch(), sort(), reverseOrder(), max(), min(), shuffle(), frequency(), swap().
// - Algorithms work closely with data structures like ArrayList, HashSet, and LinkedList.
// - These make programs efficient and powerful.