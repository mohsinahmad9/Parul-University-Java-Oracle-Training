/*Ajay is  developing a system for a library to keep track of book borrowings. Each book has a unique identifier, and every borrowing record contains the book identifier and the number of times it has been borrowed. Your task is to create a program that reads a list of borrowing records and prints each book identifier along with the total number of times it has been borrowed.
*/
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class MainMapAjay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of Records : ");
        int n = sc.nextInt(); // number of records
        sc.nextLine(); // consume newline
        Map<String, Integer> borrowMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Id  : ");
			String bookId = sc.next();
			System.out.print("Its Count  : ");
            int count = sc.nextInt();
            // If book already exists, add to previous count
            borrowMap.put(bookId,
                    borrowMap.getOrDefault(bookId, 0) + count);
        }
        // Print results
		System.out.println("Id\tCounts ");
        for (Map.Entry<String, Integer> entry : borrowMap.entrySet()) {
            System.out.println(entry.getKey() + "\t" + entry.getValue());
        }
        sc.close();
    }
}