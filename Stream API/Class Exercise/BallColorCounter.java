Sham is counting the number of balls of a specific color in a bucket. Each ball is represented by a character from 'a' to 'z' in a string. Sham wants to find the number of occurrences of a particular color using the Stream API in Java.
Write a Java program that reads a string representing the bucket of balls and a character representing the color, and outputs the count of that color in the string.

import java.util.*;
import java.util.stream.*;

public class BallColorCounter {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the string representing balls:");
        String bucket = scanner.nextLine();

        System.out.println("Enter the color character to count:");
        char color = scanner.next().charAt(0);

        long count = bucket.chars()          // IntStream of character codes
                           .filter(c -> c == color)
                           .count();

        System.out.println("Count of '" + color + "' : " + count);

        scanner.close();
    }
}