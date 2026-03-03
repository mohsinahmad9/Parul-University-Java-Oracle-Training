Vishnu is developing a data processing module that works with a collection of string values. For analysis purposes, he needs to identify strings whose length exceeds a given threshold and compute the total length of only those qualifying strings.
Write a Java program that reads a list of strings and an integer n, then uses the Java Stream API to calculate the sum of the lengths of all strings whose length is greater than n.

import java.util.*;
import java.util.stream.*;

public class StringLengthSum {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter strings separated by space:");
        String input = scanner.nextLine();

        System.out.print("Enter the threshold value (n): ");
        int n = scanner.nextInt();

        List<String> list = Arrays.asList(input.split("\\s+"));

        int totalLength = list.stream()
                              .filter(s -> s.length() > n)
                              .mapToInt(String::length)
                              .sum();

        System.out.println("Sum of lengths (greater than " + n + "): " + totalLength);

        scanner.close();
    }
}