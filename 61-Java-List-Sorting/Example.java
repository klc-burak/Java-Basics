// Java List Sorting
// The Collections class provides useful methods for sorting lists alphabetically or numerically.
// You can use it with both ArrayList and LinkedList since they implement the List interface.

// ============================
// Example 1: Sort an ArrayList of Strings alphabetically (ascending order)
// ============================
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        Collections.sort(cars); // Sort alphabetically (A–Z)

        for (String i : cars) {
            System.out.println(i);
        }
    }
}

// ============================
// Example 2: Sort an ArrayList of Integers numerically (ascending order)
// ============================
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> myNumbers = new ArrayList<Integer>();
        myNumbers.add(33);
        myNumbers.add(15);
        myNumbers.add(20);
        myNumbers.add(34);
        myNumbers.add(8);
        myNumbers.add(12);

        Collections.sort(myNumbers); // Sort numbers from smallest to largest

        for (int i : myNumbers) {
            System.out.println(i);
        }
    }
}

// ============================
// Example 3: Sort an ArrayList of Strings in reverse/descending order
// ============================
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        Collections.sort(cars, Collections.reverseOrder()); // Sort in reverse (Z–A)

        for (String i : cars) {
            System.out.println(i);
        }
    }
}

// ============================
// Example 4: Sort an ArrayList of Integers in reverse/descending order
// ============================
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> myNumbers = new ArrayList<Integer>();
        myNumbers.add(33);
        myNumbers.add(15);
        myNumbers.add(20);
        myNumbers.add(34);
        myNumbers.add(8);
        myNumbers.add(12);

        Collections.sort(myNumbers, Collections.reverseOrder()); // Sort from largest to smallest

        for (int i : myNumbers) {
            System.out.println(i);
        }
    }
}

// ============================
// Summary Notes:
// ============================
// - Collections.sort(list): Sorts the list in ascending order (A–Z or smallest to largest).
// - Collections.sort(list, Collections.reverseOrder()): Sorts the list in descending order (Z–A or largest to smallest).
// - Works with any List type (e.g., ArrayList, LinkedList).
// - Sorting modifies the list in place (no new list is created).
// - Ideal for simple sorting; for complex sorting (e.g., custom objects), use Comparator or Stream API.