// Java Switch Statements
// The switch statement is used to select one of many code blocks to execute.

switch (expression) {
        case x:
            // code block
            break;
        case y:
            // code block
            break;
        default:
            // code block
}

// Example: Print the day name based on a number
int day = 4;
switch (day) {
        case 1:
            System.out.println("Monday");
            break;
        case 2:
            System.out.println("Tuesday");
            break;
        case 3:
            System.out.println("Wednesday");
            break;
        case 4:
            System.out.println("Thursday");
            break;
        case 5:
            System.out.println("Friday");
            break;
        case 6:
            System.out.println("Saturday");
            break;
        case 7:
            System.out.println("Sunday");
            break;
}
// Output: Thursday

// The break statement stops the switch after a matching case is executed.
// Without break, the code will continue executing the next cases.

// Example: Using default when there is no match
int day2 = 4;
switch (day2) {
        case 6:
            System.out.println("Today is Saturday");
            break;
        case 7:
            System.out.println("Today is Sunday");
            break;
        default:
        System.out.println("Looking forward to the Weekend");
}
// Output: Looking forward to the Weekend