/*
Problem Statement:
InsufficientFundsException
Create a banking system where you can perform deposit and withdrawal operations on a bank account. Implement custom exceptions InsufficientFundsException and NegativeAmountException to handle specific error scenarios.

InsufficientFundsException should be thrown if a withdrawal amount exceeds the account balance.
NegativeAmountException should be thrown if a deposit or withdrawal amount is negative.
Requirements:
Create a custom exception class InsufficientFundsException.
Create a custom exception class NegativeAmountException.
Create a BankAccount class with methods for deposit and withdrawal.
In the main method, perform various transactions and handle exceptions appropriately.


sample input:

1000



sample output:

based on the number of transactions and deplosits

If the account in the bank is less than the transaction account :

InsufficientFundsException : low balance.



Input format :
An non-negative integer.

Output format :
A error message based on the balance.

Sample test cases :
Input 1 :
1000
Output 1 :
Deposit successful. Current balance: 1500.0
Withdrawal successful. Current balance: 1300.0
Exception caught: Insufficient funds for withdrawal.
Exception caught: Deposit amount cannot be negative.
Exception caught: Withdrawal amount cannot be negative.
Input 2 :
0
Output 2 :
Deposit successful. Current balance: 500.0
Withdrawal successful. Current balance: 300.0
Exception caught: Insufficient funds for withdrawal.
Exception caught: Deposit amount cannot be negative.
Exception caught: Withdrawal amount cannot be negative

*/


import java.io.BufferedReader;
import java.io.InputStreamReader;

// Custom Exception for insufficient funds
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// Custom Exception for negative amount
class NegativeAmountException extends Exception {
    public NegativeAmountException(String message) {
        super(message);
    }
}

// BankAccount class
class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) throws NegativeAmountException {
        if (amount < 0) {
            throw new NegativeAmountException("Deposit amount cannot be negative.");
        }
        balance += amount;
        System.out.println("Deposit successful. Current balance: " + balance);
    }

    public void withdraw(double amount) throws NegativeAmountException, InsufficientFundsException {
        if (amount < 0) {
            throw new NegativeAmountException("Withdrawal amount cannot be negative.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds for withdrawal.");
        }
        balance -= amount;
        System.out.println("Withdrawal successful. Current balance: " + balance);
    }
}

// Main class
public class MainCustomException3 {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            double initialBalance = Double.parseDouble(br.readLine().trim());

            BankAccount account = new BankAccount(initialBalance);

            // 1. Deposit 500
            try {
                account.deposit(500);
            } catch (Exception e) {
                System.out.println("Exception caught: " + e.getMessage());
            }

            // 2. Withdraw 200
            try {
                account.withdraw(200);
            } catch (Exception e) {
                System.out.println("Exception caught: " + e.getMessage());
            }

            // 3. Withdraw 2000 (should cause InsufficientFundsException)
            try {
                account.withdraw(2000);
            } catch (Exception e) {
                System.out.println("Exception caught: " + e.getMessage());
            }

            // 4. Deposit -100 (should cause NegativeAmountException)
            try {
                account.deposit(-100);
            } catch (Exception e) {
                System.out.println("Exception caught: " + e.getMessage());
            }

            // 5. Withdraw -50 (should cause NegativeAmountException)
            try {
                account.withdraw(-50);
            } catch (Exception e) {
                System.out.println("Exception caught: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }
}