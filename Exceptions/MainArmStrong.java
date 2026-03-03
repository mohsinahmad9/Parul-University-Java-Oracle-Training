/*Ashok wants to determine if a given integer is an Armstrong number. He requires your help in implementing a multi-catch block to handle potential issues during user input or calculation. An Armstrong number is a number that is equal to the sum of its digits, each raised to the power of the number of digits.

For example, if you take the digits of 153 individually and cube them: (1 × 1 × 1) + (5 × 5 × 5) + (3 × 3 × 3), then add the results, you get 153, which is an Armstrong number

Create a method isArmstrongNumber that takes an integer input and returns true if it is an Armstrong number, and false otherwise. Throw an IllegalArgumentException if the input is negative.
In the main method, input an integer.
Utilize a multi-catch block to handle the following scenarios:
If the input is negative, catch IllegalArgumentException and print "Error: Input number must be non-negative."
If the input is not a valid integer, catch inputMismatchException and print "Error: Input must be a valid integer."
Finally, print the result.
*/
import java.util.Scanner;
import java.util.InputMismatchException;

public class MainArmStrong {

    // Method to check Armstrong number
    public static boolean isArmstrongNumber(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative number");
        }

        int original = n;
        int digits = 0;
        int temp = n;

        // Count number of digits
        while (temp != 0) {
            digits++;
            temp /= 10;
        }

        int sum = 0;
        temp = n;

        // Calculate sum of digits^digits
        while (temp != 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, digits);
            temp /= 10;
        }

        return sum == original;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            int num = sc.nextInt();

            boolean result = isArmstrongNumber(num);

            if (result) {
                System.out.println(num + " is an Armstrong number.");
            } else {
                System.out.println(num + " is not an Armstrong number.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: Input number must be non-negative.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Input must be a valid integer.");
        }
    }
}