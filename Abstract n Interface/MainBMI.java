import java.util.Scanner;

// Interface
interface HealthCalculator {
    double calculateBMI(double weight, double height);
}

// Implementation class
class BMICalculator implements HealthCalculator {

    @Override
    public double calculateBMI(double weight, double height) {
        if (weight <= 0 || height <= 0) {
            return -1;
        }
        return weight / (height * height);
    }
}

// Main class
public class MainBMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double weight = sc.nextDouble(); // W
        double height = sc.nextDouble(); // H

        HealthCalculator calculator = new BMICalculator();
        double bmi = calculator.calculateBMI(weight, height);

        if (bmi == -1) {
            System.out.println(-1);
        } else {
            System.out.println(bmi);
        }

        sc.close();
    }
}