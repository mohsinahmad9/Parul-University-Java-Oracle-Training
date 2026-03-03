// Calculator interface
interface Calculator {
    int add(int a, int b);
    int subtract(int a, int b);
}

// Class implementing the interface
class SimpleCalculator implements Calculator {

    @Override
    public int add(int a, int b) {
        return a + b;
    }

    @Override
    public int subtract(int a, int b) {
        return a - b;
    }
}

// Test class
public class MainCalc {
    public static void main(String[] args) {
        Calculator calc = new SimpleCalculator();

        int sum = calc.add(10, 5);
        int difference = calc.subtract(10, 5);

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
    }
}