// Java LinkedHashMap
// Stores key/value pairs in insertion order.
// Part of java.util package and implements the Map interface.
// Access elements by key; preserves insertion order.

// ============================
// Create a LinkedHashMap
// ============================
import java.util.LinkedHashMap;

public class Main {
    public static void main(String[] args) {
        // LinkedHashMap with String keys and String values
        LinkedHashMap<String, String> capitalCities = new LinkedHashMap<>();
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Delhi");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo"); // Duplicate key overwritten
        capitalCities.put("USA", "Washington DC");

        System.out.println(capitalCities);
        // Output: Insertion order preserved
        // {England=London, India=New Delhi, Austria=Wien, Norway=Oslo, USA=Washington DC}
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
// Loop Through a LinkedHashMap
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
        System.out.println("Key: " + key + ", Value: " + capitalCities.get(key));
        }

// ============================
// LinkedHashMap vs HashMap
// ============================
// HashMap: No guaranteed order, faster for random access, keys unique
// LinkedHashMap: Insertion order preserved, slightly slower due to ordering, keys unique

// ============================
// Notes: Using var (Java 10+)
// ============================
// Without var
LinkedHashMap<String, String> capitalCities2 = new LinkedHashMap<String>();

// With var
var capitalCities3 = new LinkedHashMap<String>();

// ============================
// Example: Using Map Interface
// ============================
import java.util.Map;
import java.util.LinkedHashMap;

Map<String, String> capitalCities4 = new LinkedHashMap<>();
capitalCities4.put("France", "Paris");
capitalCities4.put("Japan", "Tokyo");

// Variable declared as Map but stores LinkedHashMap object
// Provides flexibility to switch implementations later (e.g., HashMap, TreeMap)
