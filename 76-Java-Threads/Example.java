// ========================================
// Java Threads
// ========================================
// Threads allow a program to run multiple tasks at the same time.
// They can improve efficiency and perform background tasks without blocking the main program.

// ========================================
// 1. Creating a Thread by Extending Thread Class
// ========================================

public class MainExtendThread extends Thread {
    public void run() {
        System.out.println("This code is running in a thread (Extended Thread).");
    }

    public static void main(String[] args) {
        MainExtendThread thread = new MainExtendThread();
        thread.start(); // Starts the new thread
        System.out.println("This code is outside of the thread.");
    }
}

// ========================================
// 2. Creating a Thread by Implementing Runnable Interface
// ========================================

class MainRunnable implements Runnable {
    public void run() {
        System.out.println("This code is running in a thread (Runnable).");
    }

    public static void main(String[] args) {
        MainRunnable obj = new MainRunnable();
        Thread thread = new Thread(obj); // Pass Runnable to Thread constructor
        thread.start(); // Starts the thread
        System.out.println("This code is outside of the thread.");
    }
}

// ========================================
// 3. Difference between Extending Thread vs Implementing Runnable
// ========================================
// - Extending Thread: Cannot extend any other class, but simpler for quick use.
// - Implementing Runnable: Can extend another class, more flexible for complex hierarchies.

// Example:
// class MyClass extends OtherClass implements Runnable { ... }

// ========================================
// 4. Concurrency Problems Example
// ========================================

class ConcurrencyExample extends Thread {
    public static int amount = 0;

    public void run() {
        amount++;
    }

    public static void main(String[] args) {
        ConcurrencyExample thread = new ConcurrencyExample();
        thread.start(); // Thread may run before, after, or during main code execution
        System.out.println(amount); // Output is unpredictable
        amount++;
        System.out.println(amount);
    }
}

// Explanation: Because threads and main program run concurrently, the value of 'amount' is unpredictable.

// ========================================
// 5. Avoiding Concurrency Problems using isAlive()
// ========================================

class SafeConcurrencyExample extends Thread {
    public static int amount = 0;

    public void run() {
        amount++;
    }

    public static void main(String[] args) {
        SafeConcurrencyExample thread = new SafeConcurrencyExample();
        thread.start();

        // Wait until thread finishes execution
        while (thread.isAlive()) {
            System.out.println("Waiting...");
        }

        // Safe to update shared variable after thread finishes
        System.out.println("Main: " + amount);
        amount++;
        System.out.println("Main: " + amount);
    }
}

// Note:
// - isAlive() checks whether a thread is still running.
// - Sharing as few variables as possible between threads helps avoid concurrency issues.
// - For more advanced concurrency control, use synchronized blocks, locks, or concurrent classes.