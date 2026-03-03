/*
Create an integer queue and perform the following operations in it.
Add elements to the queue.
Remove the element from the queue.
Print the head of the queue.
Then print the size of the queue.
Print the status of the searched element.
Input format :
The first line consists of the value of n.
The next n lines consist of the queue elements.
The last line consists of the element to be searched.
Output format :
The first line of the output prints the queue elements.
The second line prints the removed element.
The third line prints the queue after removing the head element.
The fourth line prints the head of the queue.
The fifth line prints the size of the queue.
The last line prints the status of the searched element.
*/
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class MainLinkedListQueue {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Queue<Integer> queue = new LinkedList<>();

        int n = sc.nextInt();

        // Add elements to queue
        for (int i = 0; i < n; i++) {
            queue.add(sc.nextInt());
        }

        // Print queue elements
        for (Integer num : queue) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Remove head element
        Integer removed = queue.poll();
        System.out.println(removed);

        // Print queue after removal
        for (Integer num : queue) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Print head of queue
        System.out.println(queue.peek());

        // Print size of queue
        System.out.println(queue.size());

        // Search element
        int searchElement = sc.nextInt();

        if (queue.contains(searchElement)) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }

        sc.close();
    }
}