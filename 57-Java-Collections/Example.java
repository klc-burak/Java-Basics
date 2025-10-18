/*
Java Collections Framework Overview

The Java Collections Framework provides a standardized way to work with groups of objects.
It includes interfaces like List, Set, and Map, and classes like ArrayList, HashSet, and HashMap that implement these interfaces.
All classes and interfaces are part of the java.util package.

Think of the Collections Framework as a toolbox:
- Interfaces define what operations are possible (e.g., add, remove, search, iterate).
- Classes provide the actual implementation of these operations.

Core Interfaces:

1) List
   - ArrayList, LinkedList
   - Ordered collection that allows duplicate elements
   - Use when element order matters and duplicates are allowed

2) Set
   - HashSet, TreeSet, LinkedHashSet
   - Collection of unique elements
   - Use when duplicates are not allowed
   - TreeSet is sorted, LinkedHashSet maintains insertion order

3) Map
   - HashMap, TreeMap, LinkedHashMap
   - Stores key-value pairs with unique keys
   - Use when you want to associate values with unique keys
   - TreeMap is sorted, LinkedHashMap maintains insertion order

Overview of Common Classes:

- List Classes:
   * ArrayList: Resizable array, maintains order, allows duplicates
   * LinkedList: Efficient for inserting/removing elements at arbitrary positions

- Set Classes:
   * HashSet: Unordered, unique elements
   * TreeSet: Sorted set, unique elements
   * LinkedHashSet: Maintains insertion order, unique elements

- Map Classes:
   * HashMap: Key-value pairs, no specific order
   * TreeMap: Sorted by keys
   * LinkedHashMap: Maintains insertion order of keys

Guidelines:

- Use List when order matters and duplicates are allowed.
- Use Set when uniqueness is required.
- Use Map when you need key-value associations.

The Collections Framework provides flexibility, efficiency, and standardized methods for managing and manipulating data.
*/

