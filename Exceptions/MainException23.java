/*
Imagine you are building a calculator application that allows users to enter two numbers and get their sum. You must handle the case where the user enters a non-numeric input by displaying an error message.

Write a program to calculate the sum of two numbers using the addition operator and handle invalid input using exception handling.

Notes

Use a try-catch block to handle invalid input.
Ensure that the sum does not exceed the limits of long.
*/
import java.util.Scanner;
import java.util.InputMismatchException;

public class MainException23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            long a = sc.nextLong();

            System.out.print("Enter second number: ");
            long b = sc.nextLong();

            // Check for overflow before addition
            if ((b > 0 && a > Long.MAX_VALUE - b) || (b < 0 && a < Long.MIN_VALUE - b)) {
                System.out.println("Error: Sum exceeds the limits of long.");
            } else {
                long sum = a + b;
                System.out.println("Sum = " + sum);
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter numeric values only.");
        } finally {
            sc.close();
        }
    }
}