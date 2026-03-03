/*
Sheela is developing a string processing utility to identify the longest string in a collection of strings. The program should leverage parallel streams to efficiently process the list.
If multiple strings have the same maximum length, the program should select the second string encountered among them as the longest.
Write a Java program that reads a list of strings and outputs the longest string using the parallel Stream API, following the tie-breaking rule above.
*/
import java.util.*;
import java.util.stream.*;

public class LongestStringParallel {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter strings separated by space:");
        String input = scanner.nextLine();

        List<String> strings = Arrays.asList(input.split("\\s+"));

        // Step 1: Find maximum length using parallel stream
        int maxLength = strings
                .parallelStream()
                .mapToInt(String::length)
                .max()
                .orElse(0);

        // Step 2: Filter strings with max length
        List<String> maxStrings = strings
                .parallelStream()
                .filter(s -> s.length() == maxLength)
                .collect(Collectors.toList());

        // Step 3: Apply tie-breaking rule
        String result;
        if (maxStrings.size() > 1) {
            result = maxStrings.get(1); // second encountered
        } else if (maxStrings.size() == 1) {
            result = maxStrings.get(0);
        } else {
            result = "";
        }

        System.out.println("Longest string: " + result);
        scanner.close();
    }
}