/*
Now we are going to calculate the interest based on the balance for a bank application. Use threads to calculate the interest and final amount. Finally print the interest and the final balance.

Create a class Account that extends thread class with the following private attributes.


Include appropriate getters and setters.

Create default constructor and a parameterized constructor.

Override the run() method to calculate and display the interest and balance.

If the balance is greater than or equal to 10000 then the rate of interest is 8% else 5%.

Create a driver class Main. The interest and balance for each account is calculated by separate threads. The Threads print the interest and final balance of the accounts.
*/

import java.util.Scanner;
class Account extends Thread {

    // Private attributes
    private int accountNumber;
    private double balance;
    private double interest;
    private double finalBalance;

    // Default constructor
    public Account() {
    }

    // Parameterized constructor
    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getters and Setters
    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getInterest() {
        return interest;
    }

    public double getFinalBalance() {
        return finalBalance;
    }

    // Overriding run method
    @Override
    public void run() {

        double rate;

        if (balance >= 10000) {
            rate = 0.08;
        } else {
            rate = 0.05;
        }

        interest = balance * rate;
        finalBalance = balance + interest;

        System.out.println("Account No: " + accountNumber);
        System.out.printf("Interest: %.2f%n", interest);
        System.out.printf("Final Balance: %.2f%n", finalBalance);
        System.out.println("-----------------------------");
    }
}



public class MainThreadAccountClass {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of accounts: ");
        int n = sc.nextInt();

        Account[] accounts = new Account[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details for Account " + (i + 1));
            System.out.print("Account Number: ");
            int accNo = sc.nextInt();

            System.out.print("Balance: ");
            double balance = sc.nextDouble();

            accounts[i] = new Account(accNo, balance);
            accounts[i].start();   // Start thread
        }

        // Wait for all threads to complete
        for (int i = 0; i < n; i++) {
            accounts[i].join();
        }

        System.out.println("\nAll accounts processed successfully.");
    }
}