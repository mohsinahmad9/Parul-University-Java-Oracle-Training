import java.util.Scanner;

// Interface
interface NumberChecker {
    boolean isPrime(int number);
}

// Implementation class
class PrimeNumberChecker implements NumberChecker {

    @Override
    public boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}

// Main class
public class MainPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        NumberChecker checker = new PrimeNumberChecker();
        boolean result = checker.isPrime(n);

        if (result) {
            System.out.println("The number is prime.");
        } else {
            System.out.println("The number is not prime.");
        }

        sc.close();
    }
}