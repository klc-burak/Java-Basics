// Java Regular Expressions
// -------------------------
// A regular expression (regex) is a sequence of characters that defines a search pattern.
// Regex is used for searching, matching, and replacing text efficiently.
// In Java, the regex functionality is provided through the `java.util.regex` package.

// ========================================
// Main Classes in java.util.regex
// ========================================
// Pattern  → Defines the regex pattern to be searched.
// Matcher  → Performs the search operation based on a given pattern.
// PatternSyntaxException → Indicates syntax errors in regex patterns.

// ========================================
// Example 1: Basic Pattern Matching
// ========================================
// Find if the word "Java" exists in a given string.

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        // Define a pattern to search for the word "Java" (case-insensitive)
        Pattern pattern = Pattern.compile("Java", Pattern.CASE_INSENSITIVE);
        // Create a matcher to search in the input string
        Matcher matcher = pattern.matcher("I am learning java programming!");
        // Check if the pattern is found
        boolean matchFound = matcher.find();
        if (matchFound) {
            System.out.println("Match found");
        } else {
            System.out.println("Match not found");
        }
    }
}

// Output: Match found

// ========================================
// Flags in Pattern.compile()
// ========================================
// Pattern.CASE_INSENSITIVE → Ignores letter case.
// Pattern.LITERAL → Treats special characters as normal text.
// Pattern.UNICODE_CASE → Works with international alphabets for case-insensitive matching.


// ========================================
// Example 2: Using Different Flags
// ========================================

import java.util.regex.*;

class RegexFlagsExample {
    public static void main(String[] args) {
        Pattern pattern = Pattern.compile("hello", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
        Matcher matcher = pattern.matcher("HeLLo World");
        System.out.println(matcher.find()); // Output: true
    }
}

// ========================================
// Regex Patterns Overview
// ========================================
// Bracket Expressions:
// [abc]   → Matches any one of 'a', 'b', or 'c'.
// [^abc]  → Matches any character except 'a', 'b', or 'c'.
// [0-9]   → Matches any digit between 0 and 9.


// ========================================
// Example 3: Using Brackets
// ========================================
// Find all digits in a string using [0-9] pattern

import java.util.regex.*;

class BracketExample {
    public static void main(String[] args) {
        Pattern pattern = Pattern.compile("[0-9]");
        Matcher matcher = pattern.matcher("Order number: 12345");
        while (matcher.find()) {
            System.out.println("Digit found: " + matcher.group());
        }
    }
}

// Output:
// Digit found: 1
// Digit found: 2
// Digit found: 3
// Digit found: 4
// Digit found: 5

// ========================================
// Common Metacharacters
// ========================================
// |   → OR operator. Example: cat|dog matches either "cat" or "dog".
// .   → Any single character.
// ^   → Start of string. Example: ^Hello matches "Hello world".
// $   → End of string. Example: world$ matches "Hello world".
// \d  → Digit (0–9).
// \s  → Whitespace.
// \b  → Word boundary. Example: \bJava matches "Java" at word start.
// \uxxxx → Unicode character (e.g. \u005A → Z).


// ========================================
// Example 4: Using Metacharacters
// ========================================
// Use \b to find the exact word "Java"

import java.util.regex.*;

class MetaExample {
    public static void main(String[] args) {
        Pattern pattern = Pattern.compile("\\bJava\\b");
        Matcher matcher = pattern.matcher("I love Java programming.");
        if (matcher.find()) {
            System.out.println("Word 'Java' found!");
        }
    }
}

// Output: Word 'Java' found!

// ========================================
// Quantifiers in Regular Expressions
// ========================================
// n+     → One or more occurrences of n
// n*     → Zero or more occurrences of n
// n?     → Zero or one occurrence of n
// n{x}   → Exactly x occurrences of n
// n{x,y} → Between x and y occurrences of n
// n{x,}  → At least x occurrences of n


// ========================================
// Example 5: Using Quantifiers
// ========================================
// Match sequences of 'a' occurring 2 to 3 times

import java.util.regex.*;

class QuantifierExample {
    public static void main(String[] args) {
        Pattern pattern = Pattern.compile("a{2,3}");
        Matcher matcher = pattern.matcher("aa aaaa aaaa a");
        while (matcher.find()) {
            System.out.println("Match: " + matcher.group());
        }
    }
}

// Output:
// Match: aa
// Match: aaa
// Match: aaa

// ========================================
// Summary
// ========================================
// - Regex helps find and manipulate text efficiently.
// - Use Pattern and Matcher from java.util.regex.
// - Flags modify the matching behavior (e.g., case-insensitive).
// - Brackets, metacharacters, and quantifiers define complex search patterns.
// - find(), matches(), and group() are key Matcher methods for regex operations.