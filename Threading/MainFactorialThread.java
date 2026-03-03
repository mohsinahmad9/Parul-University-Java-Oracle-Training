/*
Raju wants to develop a Java application that calculates the factorial of numbers using multiple threads. The user specifies the number of factorials to calculate, and each factorial calculation is performed by a separate thread. The program must ensure that all factorials are computed and printed in descending order once all threads have completed their calculations. To achieve this, the program will utilize thread synchronization to coordinate the computation and ensure safe access to shared resources.
*/

import java.util.Scanner;

class FactorialTask extends Thread {

    private int number;
    private long[] results;

    public FactorialTask(int number, long[] results) {
        this.number = number;
        this.results = results;
    }

    private long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    @Override
    public void run() {
        long value = factorial(number);

        // Synchronize while writing to shared array
        synchronized (results) {
            results[number - 1] = value;
        }
    }
}

public class MainFactorialThread {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many factorials to calculate: ");
        int n = sc.nextInt();

        long[] results = new long[n];
        Thread[] threads = new Thread[n];

        // Create and start threads
        for (int i = 1; i <= n; i++) {
            threads[i - 1] = new FactorialTask(i, results);
            threads[i - 1].start();
        }

        // Wait for all threads to finish
        for (int i = 0; i < n; i++) {
            threads[i].join();
        }

        // Print in descending order
        System.out.println("\nFactorials in Descending Order:");
        for (int i = n; i >= 1; i--) {
            System.out.println(i + "! = " + results[i - 1]);
        }
    }
}


/*
import java.util.*;

class FactorialTask extends Thread {

    private int number;
    private Map<Integer, Long> resultMap;

    public FactorialTask(int number, Map<Integer, Long> resultMap) {
        this.number = number;
        this.resultMap = resultMap;
    }

    private long calculateFactorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    @Override
    public void run() {
        long result = calculateFactorial(number);

        // Synchronize while writing to shared map
        synchronized (resultMap) {
            resultMap.put(number, result);
        }
    }
}

public class MainFactorialThread {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many factorials to calculate: ");
        int n = sc.nextInt();

        Map<Integer, Long> resultMap = new HashMap<>();
        List<Thread> threads = new ArrayList<>();

        // Create and start threads
        for (int i = 1; i <= n; i++) {
            Thread t = new FactorialTask(i, resultMap);
            threads.add(t);
            t.start();
        }

        // Wait for all threads to finish
        for (Thread t : threads) {
            t.join();
        }

        // Print in descending order
        System.out.println("\nFactorials in Descending Order:");

        resultMap.keySet().stream()
                .sorted(Comparator.reverseOrder())
                .forEach(key ->
                        System.out.println(key + "! = " + resultMap.get(key))
                );
    }
}*/