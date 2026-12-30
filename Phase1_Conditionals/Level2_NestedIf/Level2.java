/*
 * =========================================================================
 * PHASE 1 – LEVEL 2: NESTED IF & MULTIPLE CONDITIONS
 * Personal Reference Edition
 * =========================================================================
 */

import java.util.Scanner; // Imports Scanner class to read user input from the keyboard

public class Level2 { // Class name must match the filename: Level2.java

    // Shared Scanner object so every method (q1–q10) can read input without creating new ones
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) { // Entry point where the program starts running
        System.out.println("=== Phase 1 - Level 2 Menu ==="); // Prints header
        System.out.print("Enter question number to run (1-10): "); // Prompts user on the same line
        int choice = sc.nextInt(); // Reads an integer and stores it in 'choice'

        // Modern switch expression routes the user's choice to the matching method
        switch (choice) {
            case 1 -> q1();   // Calls q1() if choice is 1
            case 2 -> q2();   // Calls q2() if choice is 2
            case 3 -> q3();   // Calls q3() if choice is 3
            case 4 -> q4();   // Calls q4() if choice is 4
            case 5 -> q5();   // Calls q5() if choice is 5
            case 6 -> q6();   // Calls q6() if choice is 6
            case 7 -> q7();   // Calls q7() if choice is 7
            case 8 -> q8();   // Calls q8() if choice is 8
            case 9 -> q9();   // Calls q9() if choice is 9
            case 10 -> q10(); // Calls q10() if choice is 10
            default -> System.out.println("Invalid choice. Enter a number from 1 to 10."); // Runs if input is outside 1-10
        }

        sc.close(); // Closes the Scanner to free up system resources
    }

    // =========================================================================
    // Q1. Take three sides and check if they form a valid triangle.
    // =========================================================================
    /*
     * Logic: All three sides must be positive (> 0), and by the Triangle
     *        Inequality Theorem, the sum of any two sides must be strictly
     *        greater than the third side.
     *
     * Sample Input / Output:
     *   Input : 3, 4, 5   -> Output: Valid triangle
     *   Input : 1, 2, 10  -> Output: Not a valid triangle
     */
    static void q1() {
        System.out.print("Enter 1st side: "); // Prompts for side a
        int a = sc.nextInt(); // Reads side a
        System.out.print("Enter 2nd side: "); // Prompts for side b
        int b = sc.nextInt(); // Reads side b
        System.out.print("Enter 3rd side: "); // Prompts for side c
        int c = sc.nextInt(); // Reads side c

        // Checks positivity AND all three triangle inequality combinations
        if (a > 0 && b > 0 && c > 0 && (a + b > c && a + c > b && b + c > a)) {
            System.out.println("Valid triangle"); // All conditions passed
        } else {
            System.out.println("Not a valid triangle"); // At least one condition failed
        }
    }

    // =========================================================================
    // Q2. If the sides form a valid triangle, determine whether it is
    //     equilateral, isosceles, or scalene.
    // =========================================================================
    /*
     * Logic: Outer 'if' checks if the triangle is valid first.
     *        Nested 'if' classifies it:
     *        - All 3 sides equal      -> Equilateral
     *        - Any 2 sides equal      -> Isosceles
     *        - All 3 sides different  -> Scalene
     *
     * Sample Input / Output:
     *   Input : 5, 5, 5  -> Output: Equilateral
     *   Input : 5, 5, 8  -> Output: Isosceles
     *   Input : 3, 4, 5  -> Output: Scalene
     */
    static void q2() {
        System.out.print("Enter 1st side: "); // Prompts for side a
        int a = sc.nextInt(); // Reads side a
        System.out.print("Enter 2nd side: "); // Prompts for side b
        int b = sc.nextInt(); // Reads side b
        System.out.print("Enter 3rd side: "); // Prompts for side c
        int c = sc.nextInt(); // Reads side c

        if (a > 0 && b > 0 && c > 0 && (a + b > c && a + c > b && b + c > a)) { // Outer validity check
            if (a == b && b == c) { // Checks if all three sides are identical
                System.out.println("Equilateral");
            } else if (a == b || b == c || c == a) { // Checks if any two sides match
                System.out.println("Isosceles");
            } else { // All three sides are different
                System.out.println("Scalene");
            }
        } else { // Runs when sides cannot form a triangle at all
            System.out.println("Not a valid triangle");
        }
    }

    // =========================================================================
    // Q3. Take marks (0-100) and print the corresponding grade (A/B/C/D/F).
    // =========================================================================
    /*
     * Logic: Outer 'if' validates marks are within 0 to 100.
     *        Nested 'else if' checks from highest threshold downward so upper
     *        bounds don't need to be repeated.
     *
     * Sample Input / Output:
     *   Input : 84   -> Output: B
     *   Input : 42   -> Output: F
     *   Input : 105  -> Output: Invalid marks
     */
    static void q3() {
        System.out.print("Enter total marks (0-100): "); // Prompts for marks
        int marks = sc.nextInt(); // Reads marks as an integer

        if (marks >= 0 && marks <= 100) { // Ensures marks are in the valid range 0–100
            if (marks >= 90) { // 90–100
                System.out.println("A");
            } else if (marks >= 80) { // 80–89 (since >= 90 was already false)
                System.out.println("B");
            } else if (marks >= 70) { // 70–79
                System.out.println("C");
            } else if (marks >= 50) { // 50–69
                System.out.println("D");
            } else { // 0–49
                System.out.println("F");
            }
        } else { // Marks are negative or above 100
            System.out.println("Invalid marks");
        }
    }

    // =========================================================================
    // Q4. Check if one of two given numbers is a multiple of the other.
    // =========================================================================
    /*
     * Logic: Guard against 0 first to avoid ArithmeticException (/ by zero).
     *        Then check if 'a' divides 'b' evenly OR 'b' divides 'a' evenly.
     *
     * Sample Input / Output:
     *   Input : 6, 18  -> Output: One is a multiple of the other
     *   Input : 5, 12  -> Output: Not multiples of each other
     *   Input : 0, 7   -> Output: Cannot check multiples with zero
     */
    static void q4() {
        System.out.print("Enter first number: "); // Prompts for 'a'
        int a = sc.nextInt(); // Reads 'a'
        System.out.print("Enter second number: "); // Prompts for 'b'
        int b = sc.nextInt(); // Reads 'b'

        if (a == 0 || b == 0) { // Prevents dividing by zero in the modulus step below
            System.out.println("Cannot check multiples with zero");
        } else if (a % b == 0 || b % a == 0) { // Checks divisibility in both directions
            System.out.println("One is a multiple of the other");
        } else { // Neither divides the other cleanly
            System.out.println("Not multiples of each other");
        }
    }

    // =========================================================================
    // Q5. Take the hour of the day (0-23) and print "Good Morning",
    //     "Good Afternoon", "Good Evening", or "Good Night".
    // =========================================================================
    /*
     * Logic: Outer 'if' validates 24-hour format (0–23).
     *        Inner ranges specify both lower and upper bounds so hours 0–4
     *        fall cleanly into "Good Night".
     *
     * Sample Input / Output:
     *   Input : 9   -> Output: Good Morning
     *   Input : 14  -> Output: Good Afternoon
     *   Input : 2   -> Output: Good Night
     */
    static void q5() {
        System.out.print("Enter hour of the day (0-23): "); // Prompts for hour
        int a = sc.nextInt(); // Reads hour into 'a'

        if (a >= 0 && a <= 23) { // Validates 24-hour range
            if (a >= 5 && a <= 11) { // 5 AM to 11 AM
                System.out.println("Good Morning");
            } else if (a >= 12 && a <= 16) { // 12 PM to 4 PM
                System.out.println("Good Afternoon");
            } else if (a >= 17 && a <= 20) { // 5 PM to 8 PM
                System.out.println("Good Evening");
            } else { // Remaining valid hours: 21–23 and 0–4
                System.out.println("Good Night");
            }
        } else { // Outside 0–23
            System.out.println("Enter valid hour of the day (0-23)");
        }
    }

    // =========================================================================
    // Q6. Check voting eligibility for a given age (18+).
    // =========================================================================
    /*
     * Logic: Reject negative ages first, then check if age is 18 or older.
     *
     * Sample Input / Output:
     *   Input : 20  -> Output: Eligible to vote
     *   Input : 15  -> Output: Not eligible to vote
     *   Input : -3  -> Output: Enter a valid age
     */
    static void q6() {
        System.out.print("Enter age: "); // Prompts for age
        int age = sc.nextInt(); // Reads age

        if (age < 0) { // Guards against invalid negative age
            System.out.println("Enter a valid age");
        } else if (age >= 18) { // Meets the 18+ eligibility requirement
            System.out.println("Eligible to vote");
        } else { // Age is between 0 and 17
            System.out.println("Not eligible to vote");
        }
    }

    // =========================================================================
    // Q7. Take two numbers and determine whether both are even, both are odd,
    //     or one is even and one is odd.
    // =========================================================================
    /*
     * Logic: Check if both are even, then if both are odd. If neither is true,
     *        the only remaining possibility is one even and one odd.
     *
     * Sample Input / Output:
     *   Input : 4, 8  -> Output: Both are even numbers
     *   Input : 3, 9  -> Output: Both are odd numbers
     *   Input : 4, 7  -> Output: One is even and the other one is odd
     */
    static void q7() {
        System.out.print("Enter 1st number: "); // Prompts for first number
        int a = sc.nextInt(); // Reads 'a'
        System.out.print("Enter 2nd number: "); // Prompts for second number
        int b = sc.nextInt(); // Reads 'b'

        if (a % 2 == 0 && b % 2 == 0) { // Remainder 0 for both -> both even
            System.out.println("Both are even numbers");
        } else if (a % 2 != 0 && b % 2 != 0) { // Non-zero remainder for both -> both odd
            System.out.println("Both are odd numbers");
        } else { // One remainder is 0, the other is non-zero
            System.out.println("One is even and the other one is odd");
        }
    }

    // =========================================================================
    // Q8. Take an alphabet character and check if it lies between 'a' and 'm'
    //     or 'n' and 'z'.
    // =========================================================================
    /*
     * Logic: Convert to lowercase so both uppercase and lowercase inputs work.
     *        Use Character.isLetter() to ensure the input is actually a letter.
     *
     * Sample Input / Output:
     *   Input : G  -> Output: Lies between a and m
     *   Input : r  -> Output: Lies between n and z
     *   Input : 4  -> Output: Enter a valid character
     */
    static void q8() {
        System.out.print("Enter character: "); // Prompts for a character
        char ch = sc.next().charAt(0); // Reads the first character of user input
        char lower = Character.toLowerCase(ch); // Converts to lowercase (e.g., 'G' -> 'g')

        if (Character.isLetter(lower)) { // Ensures input is an alphabet letter (a-z)
            if (lower >= 'a' && lower <= 'm') { // First half of the alphabet
                System.out.println("Lies between a and m");
            } else { // Second half of the alphabet ('n' to 'z')
                System.out.println("Lies between n and z");
            }
        } else { // Input was a digit or symbol
            System.out.println("Enter a valid character");
        }
    }

    // =========================================================================
    // Q9. Take a day number (1-7) and print the corresponding day name.
    // =========================================================================
    /*
     * Logic: Use a switch expression to map exact integers (1–7) to day names.
     *        'default' handles any invalid number outside 1–7.
     *
     * Sample Input / Output:
     *   Input : 3  -> Output: Wednesday
     *   Input : 9  -> Output: Enter valid day (1-7)
     */
    static void q9() {
        System.out.print("Enter day number (1-7): "); // Prompts for day number
        int a = sc.nextInt(); // Reads day number

        switch (a) { // Matches 'a' against exact day values
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Enter valid day (1-7)"); // Invalid input fallback
        }
    }

    // =========================================================================
    // Q10. Take a month number (1-12) and print the number of days in that
    //      month (ignore leap years).
    // =========================================================================
    /*
     * Logic: Group months sharing the same day count using comma-separated
     *        switch cases to keep the code clean and avoid repetition.
     *
     * Sample Input / Output:
     *   Input : 4   -> Output: 30
     *   Input : 2   -> Output: 28
     *   Input : 12  -> Output: 31
     */
    static void q10() {
        System.out.print("Enter month number (1-12): "); // Prompts for month number
        int a = sc.nextInt(); // Reads month number

        switch (a) { // Groups months by day count
            case 1, 3, 5, 7, 8, 10, 12 -> System.out.println("31"); // Months with 31 days
            case 4, 6, 9, 11 -> System.out.println("30");           // Months with 30 days
            case 2 -> System.out.println("28");                     // February (non-leap year)
            default -> System.out.println("Enter valid month (1-12)"); // Invalid month fallback
        }
    }
}
