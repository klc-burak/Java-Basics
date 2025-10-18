// Java TreeMap
// Stores key/value pairs in sorted order by key.
// Part of java.util package and implements the Map interface.
// Access elements by key; keys are automatically sorted.

// ============================
// Create a TreeMap
// ============================
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        // TreeMap with String keys and String values
        TreeMap<String, String> capitalCities = new TreeMap<>();
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Delhi");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo"); // Duplicate key overwritten
        capitalCities.put("USA", "Washington DC");

        System.out.println(capitalCities);
        // Output: Keys are sorted alphabetically
        // {Austria=Wien, England=London, India=New Delhi, Norway=Oslo, USA=Washington DC}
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
// Loop Through a TreeMap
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
// TreeMap vs HashMap
// ============================
// HashMap: No guaranteed order, allows one null key, faster (no sorting)
// TreeMap: Sorted by keys, does not allow null keys, slower (maintains sorted order)

// ============================
// Notes: Using var (Java 10+)
// ============================
// Without var
TreeMap<String, String> capitalCities2 = new TreeMap<String>();

// With var
var capitalCities3 = new TreeMap<String>();

// ============================
// Example: Using Map Interface
// ============================
import java.util.Map;
import java.util.TreeMap;

Map<String, String> capitalCities4 = new TreeMap<>();
capitalCities4.put("France", "Paris");
capitalCities4.put("Japan", "Tokyo");

// Note: Variable declared as Map but stores TreeMap object
// Provides flexibility to switch implementations later (e.g., HashMap, LinkedHashMap)