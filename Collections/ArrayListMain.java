/*Write a program to create the ArrayListMain class, read and store input names in an ArrayList. Subsequently, display the stored names in the order in which they were obtained.

Input format :
Number of names(N) in first-line as an integer.

N names in separate lines.

Output format :
The output prints the names.
*/
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        ArrayList<String> names = new ArrayList<>();

        // Read N names
        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            names.add(name);
        }

        // Display names in the same order
        for (String name : names) {
            System.out.println(name);
        }

        sc.close();
    }
}