/*
 * =========================================================================
 * PHASE 1 – LEVEL 1: SIMPLE CONDITIONS (GETTING STARTED)
 * Personal Reference Edition
 * =========================================================================
 */

import java.util.Scanner; // Imports Scanner class to read user input from the keyboard

public class Level1 { // Class name must match the filename: Level1.java

    // Shared Scanner object so every method (q1–q10) can read input without creating new ones
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) { // Entry point where the program starts running
        System.out.println("=== Phase 1 - Level 1 Menu ==="); // Prints header
        System.out.print("Enter question number to run (1-10): "); // Prompts user without moving to a new line
        int choice = sc.nextInt(); // Reads an integer from the user and stores it in 'choice'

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
            default -> System.out.println("Invalid choice. Enter a number from 1 to 10."); // Runs if input is not 1-10
        }

        sc.close(); // Closes the Scanner to free up system resources
    }

    // =========================================================================
    // Q1. Take a number and print whether it's positive, negative, or zero.
    // =========================================================================
    /*
     * Logic: Compare the number against 0 using if / else if / else.
     *
     * Sample Input / Output:
     *   Input : -5   -> Output: Negative
     *   Input : 12   -> Output: Positive
     *   Input : 0    -> Output: Zero
     */
    static void q1() {
        System.out.print("Enter a number: "); // Asks user for a number
        int a = sc.nextInt(); // Stores the entered integer in 'a'

        if (a > 0) { // Checks if 'a' is strictly greater than 0
            System.out.println("Positive"); // Prints Positive if true
        } else if (a < 0) { // Otherwise checks if 'a' is strictly less than 0
            System.out.println("Negative"); // Prints Negative if true
        } else { // Runs only if neither > 0 nor < 0 (meaning a == 0)
            System.out.println("Zero"); // Prints Zero
        }
    }

    // =========================================================================
    // Q2. Check if a number is even or odd.
    // =========================================================================
    /*
     * Logic: Use the modulus operator (%) to check the remainder when divided by 2.
     *        Remainder 0 means even; otherwise odd.
     *
     * Sample Input / Output:
     *   Input : 8   -> Output: Even
     *   Input : 7   -> Output: Odd
     */
    static void q2() {
        System.out.print("Enter a number: "); // Asks user for a number
        int a = sc.nextInt(); // Reads integer into 'a'

        if (a % 2 == 0) { // Checks if remainder after dividing by 2 is 0
            System.out.println("Even"); // Divisible by 2 -> Even
        } else { // Remainder is non-zero (1 or -1)
            System.out.println("Odd"); // Not divisible by 2 -> Odd
        }
    }

    // =========================================================================
    // Q3. Check if a number is divisible by 5.
    // =========================================================================
    /*
     * Logic: A number is divisible by 5 if its remainder with 5 is 0.
     *
     * Sample Input / Output:
     *   Input : 25  -> Output: Divisible by 5
     *   Input : 14  -> Output: Not divisible by 5
     */
    static void q3() {
        System.out.print("Enter a number: "); // Prompts for input
        int a = sc.nextInt(); // Stores input in 'a'

        if (a % 5 == 0) { // Checks if remainder when divided by 5 equals 0
            System.out.println("Divisible by 5"); // Runs if true
        } else { // Runs if remainder is not 0
            System.out.println("Not divisible by 5"); // Prints not divisible
        }
    }

    // =========================================================================
    // Q4. Check if a number is divisible by both 3 and 5.
    // =========================================================================
    /*
     * Logic: Use the logical AND operator (&&) so BOTH conditions must be true.
     *
     * Sample Input / Output:
     *   Input : 15  -> Output: Divisible by both 3 and 5
     *   Input : 10  -> Output: Not divisible by both 3 and 5
     */
    static void q4() {
        System.out.print("Enter a number: "); // Prompts for input
        int a = sc.nextInt(); // Reads integer into 'a'

        if (a % 3 == 0 && a % 5 == 0) { // True only if divisible by 3 AND by 5
            System.out.println("Divisible by both 3 and 5"); // Runs when both hold
        } else { // Runs if either condition fails
            System.out.println("Not divisible by both 3 and 5");
        }
    }

    // =========================================================================
    // Q5. Check if a given year is a leap year.
    // =========================================================================
    /*
     * Logic: A year is a leap year if:
     *        - It is divisible by 4 AND NOT divisible by 100, OR
     *        - It is divisible by 400.
     *
     * Sample Input / Output:
     *   Input : 2024 -> Output: Leap year
     *   Input : 1900 -> Output: Not a leap year
     *   Input : 2000 -> Output: Leap year
     */
    static void q5() {
        System.out.print("Enter year: "); // Prompts for year
        int year = sc.nextInt(); // Reads year as an integer

        // Parentheses group the century exception cleanly before applying OR (||)
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println("Leap year"); // Matches leap year rules
        } else {
            System.out.println("Not a leap year"); // Does not match
        }
    }

    // =========================================================================
    // Q6. Take two numbers and print the larger one.
    // =========================================================================
    /*
     * Logic: Compare 'a' and 'b' and handle the edge case where both are equal.
     *
     * Sample Input / Output:
     *   Input : 10, 25 -> Output: 25 is larger
     *   Input : 7, 7   -> Output: Both are equal
     */
    static void q6() {
        System.out.print("Enter a: "); // Prompts for first number
        int a = sc.nextInt(); // Reads first number
        System.out.print("Enter b: "); // Prompts for second number
        int b = sc.nextInt(); // Reads second number

        if (a > b) { // Checks if 'a' is strictly greater than 'b'
            System.out.println(a + " is larger"); // Prints 'a' using string concatenation
        } else if (b > a) { // Checks if 'b' is strictly greater than 'a'
            System.out.println(b + " is larger"); // Prints 'b'
        } else { // Runs only when a == b
            System.out.println("Both are equal");
        }
    }

    // =========================================================================
    // Q7. Take three numbers and print the largest.
    // =========================================================================
    /*
     * Logic: Check if all three are equal first. Then use >= so ties for
     *        largest (e.g., 5, 5, 2) are still reported accurately.
     *
     * Sample Input / Output:
     *   Input : 12, 45, 30 -> Output: 45 is the largest
     *   Input : 9, 9, 9    -> Output: All three are equal
     */
    static void q7() {
        System.out.print("Enter a: "); // Prompts for first number
        int a = sc.nextInt(); // Reads 'a'
        System.out.print("Enter b: "); // Prompts for second number
        int b = sc.nextInt(); // Reads 'b'
        System.out.print("Enter c: "); // Prompts for third number
        int c = sc.nextInt(); // Reads 'c'

        if (a == b && b == c) { // Checks if all three numbers are identical
            System.out.println("All three are equal");
        } else if (a >= b && a >= c) { // True if 'a' is greater than or equal to both b and c
            System.out.println(a + " is the largest");
        } else if (b >= a && b >= c) { // True if 'b' is greater than or equal to both a and c
            System.out.println(b + " is the largest");
        } else { // Otherwise 'c' must be the largest
            System.out.println(c + " is the largest");
        }
    }

    // =========================================================================
    // Q8. Take a temperature value and print "Cold", "Warm", or "Hot"
    //     using range conditions.
    // =========================================================================
    /*
     * Logic: Check thresholds in ascending order. Once t <= 5 is false,
     *        we already know t > 5 when checking t <= 30.
     *
     * Sample Input / Output:
     *   Input : 3   -> Output: Cold
     *   Input : 22  -> Output: Warm
     *   Input : 38  -> Output: Hot
     */
    static void q8() {
        System.out.print("Enter temperature: "); // Prompts for temperature
        int t = sc.nextInt(); // Reads temperature as an integer

        if (t <= 5) { // Range: anything up to and including 5
            System.out.println("Cold");
        } else if (t <= 30) { // Range: 6 to 30 (because t <= 5 was already false)
            System.out.println("Warm");
        } else { // Range: 31 and above
            System.out.println("Hot");
        }
    }

    // =========================================================================
    // Q9. Take a character and check if it's a vowel or consonant.
    // =========================================================================
    /*
     * Logic: Convert the character to lowercase so you only check 5 vowels
     *        instead of 10. Validate it is a letter before classifying.
     *
     * Sample Input / Output:
     *   Input : E   -> Output: Vowel
     *   Input : k   -> Output: Consonant
     *   Input : 5   -> Output: Enter a valid letter (a-z)
     */
    static void q9() {
        System.out.print("Enter character: "); // Prompts for a character
        char ch = sc.next().charAt(0); // Reads next word as String and takes its first character (index 0)
        char l = Character.toLowerCase(ch); // Converts 'ch' to lowercase so 'A' becomes 'a'

        if (!Character.isLetter(l)) { // '!' negates the check: true if NOT an alphabet letter
            System.out.println("Enter a valid letter (a-z)");
        } else if (l == 'a' || l == 'e' || l == 'i' || l == 'o' || l == 'u') { // Checks against all 5 vowels
            System.out.println("Vowel");
        } else { // It is a valid letter and not a vowel -> must be a consonant
            System.out.println("Consonant");
        }
    }

    // =========================================================================
    // Q10. Take a character and check whether it's uppercase, lowercase,
    //      a digit, or a special character.
    // =========================================================================
    /*
     * Logic: Characters can be compared using ASCII ranges directly
     *        ('A'-'Z', 'a'-'z', '0'-'9'). Anything else is a special character.
     *
     * Sample Input / Output:
     *   Input : G   -> Output: Uppercase
     *   Input : m   -> Output: Lowercase
     *   Input : 9   -> Output: Digit
     *   Input : @   -> Output: Special Character
     */
    static void q10() {
        System.out.print("Enter character: "); // Prompts for a character
        char ch = sc.next().charAt(0); // Reads the first character of the input

        if (ch >= 'A' && ch <= 'Z') { // Checks ASCII range for uppercase letters (65–90)
            System.out.println("Uppercase");
        } else if (ch >= 'a' && ch <= 'z') { // Checks ASCII range for lowercase letters (97–122)
            System.out.println("Lowercase");
        } else if (ch >= '0' && ch <= '9') { // Checks ASCII range for digit characters (48–57)
            System.out.println("Digit");
        } else { // Anything outside letters and digits is a symbol/special char
            System.out.println("Special Character");
        }
    }
}
