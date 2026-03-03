/*Rahul is working on a system that processes customer transactions for an online store. Each transaction contains details such as the customer ID, product ID, quantity purchased, and unit price. Your task is to create a program that reads a list of transactions and calculates the total revenue generated from each customer.
*/
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainHashMapRahul {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
		System.out.print("How many trnasactions are there : ");
        int n = sc.nextInt(); // number of transactions

        Map<String, Double> revenueMap = new HashMap<>();

        for (int i = 0; i < n; i++) {
			System.out.print("Enter Customet Id : ");
            String customerId = sc.next();
			System.out.print("Enter Product Id : ");
            String productId = sc.next();
			System.out.print("Enter Quantity : ");
            int quantity = sc.nextInt();
			System.out.print("Enter Price : ");
            double unitPrice = sc.nextDouble();

            double transactionRevenue = quantity * unitPrice;

            // Add revenue to customer total
            revenueMap.put(customerId,
                    revenueMap.getOrDefault(customerId, 0.0) + transactionRevenue);
        }

        // Print total revenue per customer
		System.out.println("Id\tRevenue");
        for (Map.Entry<String, Double> entry : revenueMap.entrySet()) {
            System.out.println(entry.getKey() + "\t" + entry.getValue());
        }

        sc.close();
    }
}