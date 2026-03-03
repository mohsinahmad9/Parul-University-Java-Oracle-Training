/*
Using Multiple Catch Blocks

Write a program that performs multiple operations, including parsing an integer from a string and accessing an array. Handle NumberFormatException and ArrayIndexOutOfBoundsException with multiple catch blocks.
Requirements:

Parse an integer from a string.
Access an element in an array.
Use multiple catch blocks to handle NumberFormatException and ArrayIndexOutOfBoundsException.

*/
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MainMultiCatch {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            // Read string to parse
            String str = br.readLine().trim();

            // Read size of array
            int n = Integer.parseInt(br.readLine().trim());

            // Read array elements (space separated)
            int[] arr = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            // Read index to access
            int index = Integer.parseInt(br.readLine().trim());

            // Try parsing integer
            int parsedNumber = Integer.parseInt(str);
            System.out.println("Parsed number: " + parsedNumber);

            // Try accessing array
            int value = arr[index];
            System.out.println("Element at index: " + value);

        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException : cannot access array element at this index.");
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }
}