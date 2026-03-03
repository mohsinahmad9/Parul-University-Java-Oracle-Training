import java.util.Scanner;

// Interface
interface AgeCalculator {
    int calculateAge(int birthYear);
}

// Implementation class
class HumanAgeCalculator implements AgeCalculator {

    @Override
    public int calculateAge(int birthYear) {
        int currentYear = 2024;
        return currentYear - birthYear;
    }
}

// Main class
public class MainAgeCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int birthYear = sc.nextInt();

        AgeCalculator calculator = new HumanAgeCalculator();
        int age = calculator.calculateAge(birthYear);

        System.out.println("You are " + age + " years old.");

        sc.close();
    }
}