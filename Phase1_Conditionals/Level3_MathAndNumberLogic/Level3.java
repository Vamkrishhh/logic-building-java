/*
 * =========================================================================
 * PHASE 1 – LEVEL 3: MATH & NUMBER LOGIC
 * Personal Reference Edition
 * =========================================================================
 */

import java.util.Scanner; // Imports Scanner class to read user input from the keyboard

public class Level3 { // Class name must match the filename: Level3.java

    // Shared Scanner object so every method (q1–q10) can read input without creating new ones
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) { // Entry point where the program starts running
        System.out.println("=== Phase 1 - Level 3 Menu ==="); // Prints header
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
    // Q1. Take a 3-digit number and check if all digits are distinct.
    // =========================================================================
    /*
     * Logic: Use Math.abs() so negative 3-digit numbers work too. Validate that
     *        the number is between 100 and 999. Extract hundreds, tens, and
     *        ones digits using division (/) and modulus (%), then compare pairs.
     *
     * Sample Input / Output:
     *   Input : 123  -> Output: Distinct
     *   Input : 121  -> Output: Not distinct
     *   Input : 45   -> Output: Enter a valid 3 digit number
     */
    static void q1() {
        System.out.print("Enter 3 digit number : "); // Prompts for input
        int a = Math.abs(sc.nextInt()); // Takes absolute value to handle negative inputs

        if (a >= 100 && a <= 999) { // Validates that 'a' has exactly 3 digits
            int third = a % 10;         // Ones digit (e.g., 123 % 10 = 3)
            int second = (a / 10) % 10; // Tens digit (e.g., 123 / 10 = 12, 12 % 10 = 2)
            int first = a / 100;        // Hundreds digit (e.g., 123 / 100 = 1)

            if (first != second && second != third && third != first) { // Checks all 3 pairs
                System.out.println("Distinct");
            } else {
                System.out.println("Not distinct");
            }
        } else {
            System.out.println("Enter a valid 3 digit number");
        }
    }

    // =========================================================================
    // Q2. Take a 3-digit number and determine if the middle digit is the
    //     largest, smallest, or neither.
    // =========================================================================
    /*
     * Logic: Extract all three digits. Compare middle digit against both
     *        first and third to see if it is strictly largest or smallest.
     *
     * Sample Input / Output:
     *   Input : 294  -> Output: Middle is largest
     *   Input : 518  -> Output: Middle is smallest
     *   Input : 147  -> Output: Neither smallest nor largest
     */
    static void q2() {
        System.out.print("Enter 3 digit number : "); // Prompts for input
        int a = Math.abs(sc.nextInt()); // Takes absolute value for negative numbers

        if (a >= 100 && a <= 999) { // Checks 3-digit range
            int third = a % 10;         // Ones digit
            int second = (a / 10) % 10; // Tens (middle) digit
            int first = a / 100;        // Hundreds digit

            if (second > first && second > third) { // Middle strictly greater than both ends
                System.out.println("Middle is largest");
            } else if (second < first && second < third) { // Middle strictly smaller than both ends
                System.out.println("Middle is smallest");
            } else { // Covers in-between values and ties
                System.out.println("Neither smallest nor largest");
            }
        } else {
            System.out.println("Enter a valid 3 digit number");
        }
    }

    // =========================================================================
    // Q3. Take a 4-digit number and check if the first and last digits are equal.
    // =========================================================================
    /*
     * Logic: Validate 4-digit range (1000–9999). Dividing by 1000 gives the
     *        first digit; modulus 10 gives the last digit.
     *
     * Sample Input / Output:
     *   Input : 4284  -> Output: First and last digits are equal
     *   Input : 1234  -> Output: First and last digits are not equal
     */
    static void q3() {
        System.out.print("Enter 4 digit number : "); // Prompts for input
        int a = Math.abs(sc.nextInt()); // Takes absolute value

        if (a >= 1000 && a <= 9999) { // Validates 4-digit range
            int fourth = a % 10;        // Ones (last) digit
            // int third = (a / 10) % 10;  // Tens digit (not needed for comparison)
            // int second = (a / 100) % 10; // Hundreds digit (not needed for comparison)
            int first = a / 1000;       // Thousands (first) digit

            if (first == fourth) { // Compares first and last digits
                System.out.println("First and last digits are equal");
            } else {
                System.out.println("First and last digits are not equal");
            }
        } else {
            System.out.println("Enter a valid 4 digit number");
        }
    }

    // =========================================================================
    // Q4. Check whether a given integer is a single-digit, double-digit,
    //     or multi-digit number.
    // =========================================================================
    /*
     * Logic: Use Math.abs() so negative numbers (like -7 or -45) are classified
     *        correctly by digit count.
     *
     * Sample Input / Output:
     *   Input : -7   -> Output: Single digit
     *   Input : 45   -> Output: Double digit
     *   Input : 320  -> Output: Multi digit
     */
    static void q4() {
        System.out.print("Enter a number : "); // Prompts for input
        int n = Math.abs(sc.nextInt()); // Removes sign before counting digits

        if (n <= 9) { // 0 to 9 -> 1 digit
            System.out.println("Single digit");
        } else if (n <= 99) { // 10 to 99 -> 2 digits
            System.out.println("Double digit");
        } else { // 100 and above -> 3 or more digits
            System.out.println("Multi digit");
        }
    }

    // =========================================================================
    // Q5. Check if a number is a multiple of 7 or ends with 7.
    // =========================================================================
    /*
     * Logic: Check the overlap case (both multiple of 7 AND ends with 7, like 7
     *        or 77) first, then check each condition individually.
     *
     * Sample Input / Output:
     *   Input : 77  -> Output: The given number is a multiple of 7 and ends with 7
     *   Input : 17  -> Output: The given number ends with 7
     *   Input : 21  -> Output: The given number is a multiple of 7
     */
    static void q5() {
        System.out.print("Enter a number : "); // Prompts for input
        int n = Math.abs(sc.nextInt()); // Removes sign so % 10 gives a positive last digit

        if (n % 7 == 0 && n % 10 == 7) { // Both conditions true (e.g., 7, 77)
            System.out.println("The given number is a multiple of 7 and ends with 7");
        } else if (n % 10 == 7) { // Ends with 7 only (e.g., 17, 27)
            System.out.println("The given number ends with 7");
        } else if (n % 7 == 0) { // Multiple of 7 only (e.g., 14, 21)
            System.out.println("The given number is a multiple of 7");
        } else {
            System.out.println("The number is neither a multiple of 7 nor ends with 7");
        }
    }

    // =========================================================================
    // Q6. Take coordinates (x, y) and determine which quadrant the point lies
    //     in, or if it lies on an axis or at the origin.
    // =========================================================================
    /*
     * Logic: Check origin (0, 0) and axes (x == 0 or y == 0) first, then check
     *        the four sign combinations for Quadrants I, II, III, and IV.
     *
     * Sample Input / Output:
     *   Input : (3, -4)  -> Output: Quadrant IV
     *   Input : (0, 5)   -> Output: Lies on Y-axis
     *   Input : (0, 0)   -> Output: Origin
     */
    static void q6() {
        System.out.print("Enter x coordinate: "); // Prompts for x
        int x = sc.nextInt(); // Reads x
        System.out.print("Enter y coordinate: "); // Prompts for y
        int y = sc.nextInt(); // Reads y

        if (x == 0 && y == 0) { // Both coordinates are 0
            System.out.println("Origin");
        } else if (x == 0) { // x is 0, y is non-zero -> sits on Y-axis
            System.out.println("Lies on Y-axis");
        } else if (y == 0) { // y is 0, x is non-zero -> sits on X-axis
            System.out.println("Lies on X-axis");
        } else if (x > 0 && y > 0) { // (+, +)
            System.out.println("Quadrant I");
        } else if (x < 0 && y > 0) { // (-, +)
            System.out.println("Quadrant II");
        } else if (x < 0 && y < 0) { // (-, -)
            System.out.println("Quadrant III");
        } else { // (+, -)
            System.out.println("Quadrant IV");
        }
    }

    // =========================================================================
    // Q7. Check if an amount can be evenly divided into 2000, 500, and 100
    //     currency notes.
    // =========================================================================
    /*
     * Logic: Since 2000 and 500 are both multiples of 100, any positive amount
     *        divisible by 100 can be formed using these notes.
     *
     * Sample Input / Output:
     *   Input : 2700  -> Output: Can be evenly divided into 2000, 500, and 100
     *   Input : 550   -> Output: Cannot be evenly divided
     */
    static void q7() {
        System.out.print("Enter amount : "); // Prompts for amount
        int a = sc.nextInt(); // Reads amount

        if (a > 0 && a % 100 == 0) { // Positive and exact multiple of 100
            System.out.println("Can be evenly divided into 2000, 500, and 100");
        } else {
            System.out.println("Cannot be evenly divided");
        }
    }

    // =========================================================================
    // Q8. Check if a number lies within the range [100, 999] (inclusive).
    // =========================================================================
    /*
     * Logic: Inclusive range check uses >= for the lower bound and <= for the
     *        upper bound joined by AND (&&).
     *
     * Sample Input / Output:
     *   Input : 100   -> Output: The number is in the range of [100, 999]
     *   Input : 999   -> Output: The number is in the range of [100, 999]
     *   Input : 1000  -> Output: Not in range
     */
    static void q8() {
        System.out.print("Enter number : "); // Prompts for input
        int a = sc.nextInt(); // Reads integer

        if (a >= 100 && a <= 999) { // True for 100 through 999 inclusive
            System.out.println("The number is in the range of [100, 999]");
        } else {
            System.out.println("Not in range");
        }
    }

    // =========================================================================
    // Q9. Take two angles of a triangle and compute the third angle.
    // =========================================================================
    /*
     * Logic: The three interior angles of a triangle always sum to 180.
     *        Validate that both angles are positive and their sum is < 180.
     *
     * Sample Input / Output:
     *   Input : 60, 70   -> Output: Third angle is 50
     *   Input : 100, 90  -> Output: Invalid angles: both must be positive and their sum must be less than 180
     */
    static void q9() {
        System.out.print("Enter a : "); // Prompts for first angle
        int a = sc.nextInt(); // Reads angle a
        System.out.print("Enter b : "); // Prompts for second angle
        int b = sc.nextInt(); // Reads angle b

        if (a > 0 && b > 0 && (a + b) < 180) { // Ensures remaining angle will be > 0
            int c = 180 - (a + b); // Computes the third angle
            System.out.println("Third angle is " + c);
        } else {
            System.out.println("Invalid angles: both must be positive and their sum must be less than 180");
        }
    }

    // =========================================================================
    // Q10. Check whether a number is a perfect square (without using sqrt).
    // =========================================================================
    /*
     * Logic: No loops or Math.sqrt(). Use Math.pow(a, 0.5) to get the root,
     *        snap it to the nearest whole number with Math.round(), and verify
     *        that root * root == a (using long to prevent int overflow).
     *
     * Sample Input / Output:
     *   Input : 25  -> Output: Is a perfect square
     *   Input : 26  -> Output: Not a perfect square
     *   Input : -9  -> Output: Not a perfect square
     */
    static void q10() {
        System.out.print("Enter a number : "); // Prompts for input
        int a = sc.nextInt(); // Reads integer

        if (a < 0) { // Negative numbers are never real perfect squares
            System.out.println("Not a perfect square");
        } else {
            long root = Math.round(Math.pow(a, 0.5)); // Computes rounded square root without sqrt()
            if (root * root == a) { // Exact match confirms it's a perfect square
                System.out.println("Is a perfect square");
            } else {
                System.out.println("Not a perfect square");
            }
        }
    }
}
