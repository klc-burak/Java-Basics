// Java Arrays
// Arrays store multiple values in a single variable instead of creating separate variables for each value.


// DECLARING ARRAYS
String[] cars;
int[] myNum;


// INITIALIZING ARRAYS
String[] carsList = {"Volvo", "BMW", "Ford", "Mazda"};
int[] numbers = {10, 20, 30, 40};


// ACCESSING ELEMENTS
String[] carsAccess = {"Volvo", "BMW", "Ford", "Mazda"};
System.out.println(carsAccess[0]); // Outputs Volvo


// CHANGING ELEMENT VALUES
String[] carsChange = {"Volvo", "BMW", "Ford", "Mazda"};
carsChange[0] = "Opel";
System.out.println(carsChange[0]); // Outputs Opel


// ARRAY LENGTH
String[] carsLength = {"Volvo", "BMW", "Ford", "Mazda"};
System.out.println(carsLength.length); // Outputs 4


// CREATING ARRAYS WITH NEW
String[] carsNew = new String[4];
carsNew[0] = "Volvo";
carsNew[1] = "BMW";
carsNew[2] = "Ford";
carsNew[3] = "Mazda";
System.out.println(carsNew[0]); // Outputs Volvo


// SHORTCUT VS NEW
String[] carsWithNew = new String[] {"Volvo", "BMW", "Ford", "Mazda"};
String[] carsShortcut = {"Volvo", "BMW", "Ford", "Mazda"};


// LOOPING THROUGH ARRAYS (for loop)
String[] carsLoop = {"Volvo", "BMW", "Ford", "Mazda"};
for (int i = 0; i < carsLoop.length; i++) {
    System.out.println(carsLoop[i]);
}


// LOOPING THROUGH ARRAYS (numbers)
int[] nums = {10, 20, 30, 40};
for (int i = 0; i < nums.length; i++) {
    System.out.println(nums[i]);
}


// SUM OF ELEMENTS
int[] numSum = {1, 5, 10, 25};
int sum = 0;
for (int i = 0; i < numSum.length; i++) {
    sum += numSum[i];
        }
System.out.println("The sum is: " + sum);


// FOR-EACH LOOP
String[] carsEach = {"Volvo", "BMW", "Ford", "Mazda"};
for (String car : carsEach) {
    System.out.println(car);
}


// INDEX + VALUE EXAMPLE
String[] seats = {"Jenny", "Liam", "Angie", "Bo"};
for (int i = 0; i < seats.length; i++) {
    System.out.println("Seat number " + i + " is taken by " + seats[i]);
}


// REAL-LIFE EXAMPLE: CALCULATE AVERAGE AGE
int[] ages = {20, 22, 18, 35, 48, 26, 87, 70};
float sumAges = 0;
int length = ages.length;
for (int age : ages) {
    sumAges += age;
}
float avg = sumAges / length;
System.out.println("The average age is: " + avg);


// FIND LOWEST AGE
int[] ageList = {20, 22, 18, 35, 48, 26, 87, 70};
int lowestAge = ageList[0];
for (int age : ageList) {
    if (lowestAge > age) {
        lowestAge = age;
    }
}
System.out.println("The lowest age in the array is: " + lowestAge);


// SKIP NEGATIVE, STOP AT ZERO
int[] numList = {3, -1, 7, 0, 9};
for (int n : numList) {
    if (n < 0) {
        continue;
    }
    if (n == 0) {
        break;
    }
    System.out.println(n);
}


// FIND MAX AND MIN
int[] values = {45, 12, 98, 33, 27};
int max = values[0];
int min = values[0];
for (int v : values) {
    if (v > max) {
        max = v;
    }
    if (v < min) {
        min = v;
    }
}
System.out.println("Max: " + max);
System.out.println("Min: " + min);


// MULTIDIMENSIONAL ARRAYS
int[][] myNumbers = { {1, 4, 2}, {3, 6, 8} };
System.out.println(myNumbers[1][2]); // Outputs 8


// CHANGE ELEMENT VALUE
int[][] myNumbersChange = { {1, 4, 2}, {3, 6, 8} };
myNumbersChange[1][2] = 9;
System.out.println(myNumbersChange[1][2]); // Outputs 9


// GET ROW AND COLUMN LENGTHS
int[][] myNumbersSize = { {1, 4, 2}, {3, 6, 8, 5, 2} };
System.out.println("Rows: " + myNumbersSize.length);
System.out.println("Cols in row 0: " + myNumbersSize[0].length);
System.out.println("Cols in row 1: " + myNumbersSize[1].length);


// LOOP THROUGH MULTIDIMENSIONAL ARRAY (nested for)
int[][] multiArray = { {1, 4, 2}, {3, 6, 8, 5, 2} };
for (int row = 0; row < multiArray.length; row++) {
    for (int col = 0; col < multiArray[row].length; col++) {
        System.out.println("myNumbers[" + row + "][" + col + "] = " + multiArray[row][col]);
    }
}


// LOOP THROUGH MULTIDIMENSIONAL ARRAY (for-each)
int[][] multiEach = { {1, 4, 2}, {3, 6, 8, 5, 2} };
for (int[] row : multiEach) {
    for (int num : row) {
        System.out.println(num);
    }
}