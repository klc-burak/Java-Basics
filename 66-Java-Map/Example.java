// Java Map Interface
// Part of Java Collections Framework.
// Used to store key-value pairs. Each key must be unique; values can be duplicated.
// Useful for associating a key (like ID or name) with a value (like age or description).

// Common implementing classes:
// HashMap - fast and unordered
// TreeMap - sorted by key
// LinkedHashMap - maintains insertion order

// Tip: Use Map to associate values with unique keys.

// ============================
// Common Map Methods
// ============================
// put()           - Adds or updates a key-value pair
// get()           - Returns the value for a given key
// remove()        - Removes the key and its value
// containsKey()   - Checks if the map contains the key
// keySet()        - Returns a set of all keys

// ============================
// Map vs Set vs List
// ============================
// Feature           List         Set                                Map
// Duplicates        Yes          No                                 Keys: No, Values: Yes
// Key-value         No           No                                 Yes
// Maintains order?  Yes          No (unless TreeSet/LinkedHashSet)  No (unless TreeMap/LinkedHashMap)

// ============================
// Example 1: HashMap Creation and Adding Items
// ============================
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, String> capitalCities = new HashMap<>();
        capitalCities.put("England", "London");
        capitalCities.put("Germany", "Berlin");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("USA", "Washington DC");

        System.out.println(capitalCities);
    }
}

// ============================
// Example 2: Access and Modify Values
// ============================
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, String> capitalCities = new HashMap<>();
        capitalCities.put("England", "London");

        // Access value by key
        System.out.println(capitalCities.get("England")); // London

        // Update value
        capitalCities.put("England", "Manchester");
        System.out.println(capitalCities.get("England")); // Manchester
    }
}

// ============================
// Example 3: Remove and Check Keys
// ============================
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, String> capitalCities = new HashMap<>();
        capitalCities.put("England", "London");
        capitalCities.put("Germany", "Berlin");

        // Remove key-value pair
        capitalCities.remove("England");

        // Check if key exists
        System.out.println(capitalCities.containsKey("Germany")); // true

        System.out.println(capitalCities.keySet()); // Print all keys
    }
}

// ============================
// Example 4: Loop through a HashMap
// ============================
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, String> capitalCities = new HashMap<>();
        capitalCities.put("England", "London");
        capitalCities.put("Germany", "Berlin");

        for (String key : capitalCities.keySet()) {
            System.out.println(key + " -> " + capitalCities.get(key));
        }
    }
}

// ============================
// Notes: Using var (Java 10+)
// ============================
// Without var
HashMap<String, String> map = new HashMap<String>();

// With var
var map = new HashMap<String>();

// ============================
// Example 5: Using Map Interface
// ============================
import java.util.Map;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        Map<String, String> capitalCities = new HashMap<>();
        capitalCities.put("England", "London");
        capitalCities.put("Germany", "Berlin");

        System.out.println(capitalCities);
    }
}

// Notes:
// - Variable declared as Map but stores HashMap object.
// - Provides flexibility to change implementation later (TreeMap or LinkedHashMap).