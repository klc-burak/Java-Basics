// ========================================
// Java Advanced Sorting
// ========================================
// In this chapter, we sort objects using Comparator and Comparable interfaces.
// This is useful when lists contain objects (like Car) instead of simple strings or numbers.

// ========================================
// 1. Comparator Interface
// ========================================

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// Define a Car class
class Car {
    public String brand;
    public String model;
    public int year;

    public Car(String b, String m, int y) {
        brand = b;
        model = m;
        year = y;
    }
}

        // Create a Comparator class to sort cars by year
        class SortByYear implements Comparator<Car> {
            public int compare(Car a, Car b) {
                // Negative if a < b, Positive if a > b, 0 if equal
                return a.year - b.year; // simpler one-line comparison
            }
        }

        public class MainComparator {
            public static void main(String[] args) {
                ArrayList<Car> myCars = new ArrayList<>();
                myCars.add(new Car("BMW", "X5", 1999));
                myCars.add(new Car("Honda", "Accord", 2006));
                myCars.add(new Car("Ford", "Mustang", 1970));

                // Sort using the comparator
                Collections.sort(myCars, new SortByYear());

                // Display the cars
                for (Car c : myCars) {
                    System.out.println(c.brand + " " + c.model + " " + c.year);
                }
            }
        }

// ========================================
// 2. Comparator with Lambda Expression
// ========================================

Collections.sort(myCars, (Car a, Car b) -> a.year - b.year);

// ========================================
// 3. Special Sorting Rules with Comparator
// ========================================

        // Example: Put even numbers before odd numbers
        class SortEvenFirst implements Comparator<Integer> {
            public int compare(Integer a, Integer b) {
                boolean aIsEven = (a % 2) == 0;
                boolean bIsEven = (b % 2) == 0;

                if (aIsEven == bIsEven) {
                    return a - b; // normal ascending sort if both are even or odd
                } else {
                    return aIsEven ? -1 : 1; // even goes first
                }
            }
        }

        class MainSpecialSort {
            public static void main(String[] args) {
                ArrayList<Integer> myNumbers = new ArrayList<>();
                myNumbers.add(33);
                myNumbers.add(15);
                myNumbers.add(20);
                myNumbers.add(34);
                myNumbers.add(8);
                myNumbers.add(12);

                Collections.sort(myNumbers, new SortEvenFirst());

                for (int i : myNumbers) {
                    System.out.println(i);
                }
            }
        }

// ========================================
// 4. Comparable Interface
// ========================================

        class CarComparable implements Comparable<CarComparable> {
            public String brand;
            public String model;
            public int year;

            public CarComparable(String b, String m, int y) {
                brand = b;
                model = m;
                year = y;
            }

            // Decide how this object compares to other objects
            public int compareTo(CarComparable other) {
                return this.year - other.year; // negative if this < other
            }
        }

        class MainComparable {
            public static void main(String[] args) {
                ArrayList<CarComparable> myCars = new ArrayList<>();
                myCars.add(new CarComparable("BMW", "X5", 1999));
                myCars.add(new CarComparable("Honda", "Accord", 2006));
                myCars.add(new CarComparable("Ford", "Mustang", 1970));

                // Sort using Comparable (no external comparator needed)
                Collections.sort(myCars);

                for (CarComparable c : myCars) {
                    System.out.println(c.brand + " " + c.model + " " + c.year);
                }
            }
        }

// ========================================
// 5. Comparator vs Comparable
// ========================================
// - Comparable: Object can compare itself with others (compareTo)
// - Comparator: Separate object defines comparison rule (compare)
// Comparator is more flexible, Comparable is simpler if you can edit the class.