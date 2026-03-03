import java.util.Scanner;

// Abstract class
abstract class Series {
    abstract double nextTerm();
}

// GeometricSeries class
class GeometricSeries extends Series {
    private double current;
    private double ratio;

    public GeometricSeries(double initial, double ratio) {
        this.current = initial;
        this.ratio = ratio;
    }

    @Override
    double nextTerm() {
        double term = current;
        current = current * ratio; // move to next term
        return term;
    }
}

// Main class
public class MainPlanet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter initial resource level: ");
        double initial = sc.nextDouble();

        System.out.print("Enter growth ratio: ");
        double ratio = sc.nextDouble();

        System.out.print("Enter number of planets: ");
        int n = sc.nextInt();

        // Create GeometricSeries object
        Series series = new GeometricSeries(initial, ratio);

        System.out.println("Predicted resource levels on each planet:");
        for (int i = 1; i <= n; i++) {
            double value = series.nextTerm();
            System.out.println("Planet " + i + ": " + value);
        }

        sc.close();
    }
}