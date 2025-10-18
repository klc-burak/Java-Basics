// Java HashMap
// Stores items in key/value pairs. Each key must be unique; values can be duplicated.
// Part of java.util package and implements the Map interface.
// Access elements by key, not by index.

// ============================
// Create a HashMap
// ============================
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        // HashMap with String keys and String values
        HashMap<String, String> capitalCities = new HashMap<>();
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Delhi");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo"); // Duplicate key overwritten
        capitalCities.put("USA", "Washington DC");

        System.out.println(capitalCities);
        // Note: Keys must be unique, latest value overwrites previous
    }
}

// ============================
// Access, Remove, and Clear Items
// ============================
capitalCities.get("England"); // Access value by key
capitalCities.remove("England"); // Remove item by key
capitalCities.clear(); // Remove all items
capitalCities.size(); // Count of unique keys

// ============================
// Loop Through a HashMap
// ============================
// Print only keys
for (String key : capitalCities.keySet()) {
        System.out.println(key);
}

// Print only values
        for (String value : capitalCities.values()) {
        System.out.println(value);
}

// Print keys and values
        for (String key : capitalCities.keySet()) {
        System.out.println("key: " + key + " value: " + capitalCities.get(key));
        }

// ============================
// HashMap with Other Types
// ============================
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        // HashMap with String keys and Integer values
        HashMap<String, Integer> people = new HashMap<>();
        people.put("John", 32);
        people.put("Steve", 30);
        people.put("Angie", 33);

        for (String key : people.keySet()) {
            System.out.println("key: " + key + " value: " + people.get(key));
        }
    }
}

// ============================
// Notes: Using var (Java 10+)
// ============================
// Without var
HashMap<String, String> capitalCities2 = new HashMap<String>();

// With var
var capitalCities3 = new HashMap<String>();

// ============================
// Example: Using Map Interface
// ============================
import java.util.Map;
import java.util.HashMap;

Map<String, String> capitalCities4 = new HashMap<>();
capitalCities4.put("France", "Paris");
capitalCities4.put("Japan", "Tokyo");

// Note: Variable declared as Map but stores HashMap object
// Provides flexibility to switch implementations later (e.g., TreeMap, LinkedHashMap)