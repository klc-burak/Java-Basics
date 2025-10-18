// Java Data Structures Overview
// Demonstrates ArrayList, HashSet, HashMap, and using an Iterator

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Iterator;

public class DataStructuresDemo {
    public static void main(String[] args) {

        // -------------------------------------------------
        // 1) ArrayList - Ordered, allows duplicates
        // -------------------------------------------------
        ArrayList<String> carsList = new ArrayList<>();
        carsList.add("Volvo");
        carsList.add("BMW");
        carsList.add("Ford");
        carsList.add("Mazda");
        System.out.println("ArrayList: " + carsList);

        // Using an Iterator with ArrayList
        Iterator<String> listIterator = carsList.iterator();
        System.out.println("Iterating ArrayList:");
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }

        // -------------------------------------------------
        // 2) HashSet - Unordered, unique elements only
        // -------------------------------------------------
        HashSet<String> carsSet = new HashSet<>();
        carsSet.add("Volvo");
        carsSet.add("BMW");
        carsSet.add("Ford");
        carsSet.add("BMW"); // Duplicate, will be ignored
        carsSet.add("Mazda");
        System.out.println("HashSet: " + carsSet);

        // -------------------------------------------------
        // 3) HashMap - Key-value pairs, keys must be unique
        // -------------------------------------------------
        HashMap<String, String> capitalCities = new HashMap<>();
        capitalCities.put("England", "London");
        capitalCities.put("Germany", "Berlin");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("USA", "Washington DC");
        System.out.println("HashMap: " + capitalCities);

        // Iterating over HashMap using keySet()
        System.out.println("Iterating HashMap:");
        for (String country : capitalCities.keySet()) {
            System.out.println(country + " -> " + capitalCities.get(country));
        }

        // -------------------------------------------------
        // Summary:
        // - ArrayList: Ordered, allows duplicates, access by index.
        // - HashSet: Unordered, unique elements, fast checks for existence.
        // - HashMap: Unordered, key-value pairs, unique keys, fast lookup by key.
        // - Iterators allow looping through elements in any collection.
        // -------------------------------------------------
    }
}