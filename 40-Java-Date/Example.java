// Java Date and Time Example
// This example demonstrates how to use the java.time package to work with dates and times.

import java.time.LocalDate;          // For current date
import java.time.LocalTime;          // For current time
import java.time.LocalDateTime;      // For current date and time
import java.time.format.DateTimeFormatter; // For formatting date-time objects

public class Main {
    public static void main(String[] args) {
        // 1. Display Current Date
        LocalDate currentDate = LocalDate.now();
        System.out.println("Current Date: " + currentDate); // Format: yyyy-MM-dd

        // 2. Display Current Time
        LocalTime currentTime = LocalTime.now();
        System.out.println("Current Time: " + currentTime); // Format: HH:mm:ss.nanoseconds

        // 3. Display Current Date and Time
        LocalDateTime currentDateTime = LocalDateTime.now();
        System.out.println("Current Date and Time: " + currentDateTime); // Format: yyyy-MM-ddTHH:mm:ss.nanoseconds

        // 4. Formatting Date and Time
        // Remove "T" and nanoseconds using DateTimeFormatter
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);
        System.out.println("Formatted Date and Time: " + formattedDateTime);

        // 5. Examples of other date formats
        DateTimeFormatter format1 = DateTimeFormatter.ofPattern("yyyy-MM-dd");      // 1988-09-29
        DateTimeFormatter format2 = DateTimeFormatter.ofPattern("dd/MM/yyyy");      // 29/09/1988
        DateTimeFormatter format3 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");     // 29-Sep-1988
        DateTimeFormatter format4 = DateTimeFormatter.ofPattern("E, MMM dd yyyy");  // Thu, Sep 29 1988

        System.out.println("Custom Format 1: " + currentDateTime.format(format1));
        System.out.println("Custom Format 2: " + currentDateTime.format(format2));
        System.out.println("Custom Format 3: " + currentDateTime.format(format3));
        System.out.println("Custom Format 4: " + currentDateTime.format(format4));
    }
}

/*
Key Points:
1. LocalDate      : Represents only the date (year, month, day).
2. LocalTime      : Represents only the time (hour, minute, second, nanoseconds).
3. LocalDateTime  : Represents both date and time.
4. DateTimeFormatter : Formats or parses date-time objects using a specified pattern.
5. "T" in LocalDateTime separates date and time.
6. Use of patterns like "dd-MM-yyyy HH:mm:ss" allows custom display formats.
7. The java.time package is recommended over the older java.util.Date and Calendar classes.
*/