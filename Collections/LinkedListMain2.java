/*Write a program to create main method in LinkedListMain class, get the names and store them in a LinkedList. Next delete the names at index X and display the remaining data in the list.

Input format :
Number of names(N) in first-line as an integer.

N names in separate lines.

The last line of the input consists of the position of the name to be deleted.
*/
import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListMain2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        LinkedList<String> list = new LinkedList<>();

        // Read N names
        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            list.add(name);
        }

        // Read index to delete
        int index = sc.nextInt();

        // Remove element at given index if valid
        if (index >= 0 && index < list.size()) {
            list.remove(index);
        }

        // Display remaining data
        for (String name : list) {
            System.out.println(name);
        }

        sc.close();
    }
}