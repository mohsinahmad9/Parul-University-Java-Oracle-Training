/*Create a program that can output the list elements , position of each element in a linked list and also determine the final element of the list.

Input format :
The Input consists of the N value.

The next Input consists of N elements.

Output format :
The output consists of the list elements in the first line.

Next N lines contains list elements with its index value.

Finally print the last element in the list.

Refer to the sample output for the format specifications.
*/
import java.util.LinkedList;
import java.util.Scanner;

public class MainLinkedList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Read number of elements
        int n = sc.nextInt();
        sc.nextLine(); // consume newline
        LinkedList<String> list = new LinkedList<>();
        // Read N elements
        for (int i = 0; i < n; i++) {
            String element = sc.nextLine();
            list.add(element);
        }
        // Print all elements in one line
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if (i < list.size() - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
        // Print each element with its index
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i) + " " + i);
        }
        // Print the last element
        if (!list.isEmpty()) {
            System.out.println(list.getLast());
        }
        sc.close();
    }
}