import java.util.Scanner;

// Abstract class
abstract class GradeCalculator {
    abstract double calculateGradePoints(Subject[] subjects);
}

// Subject class
class Subject {
    private int credits;
    private double gradePoint;

    public Subject(int credits, double gradePoint) {
        this.credits = credits;
        this.gradePoint = gradePoint;
    }

    public int getCredits() {
        return credits;
    }

    public double getGradePoint() {
        return gradePoint;
    }
}

// Concrete class to calculate CGPA
class CGPACalculator extends GradeCalculator {

    @Override
    double calculateGradePoints(Subject[] subjects) {
        double totalWeightedPoints = 0;
        int totalCredits = 0;

        for (Subject s : subjects) {
            totalWeightedPoints += s.getCredits() * s.getGradePoint();
            totalCredits += s.getCredits();
        }

        if (totalCredits == 0) {
            return 0;
        }

        return totalWeightedPoints / totalCredits;
    }
}

// Main class
public class MainCGPA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        Subject[] subjects = new Subject[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Subject " + (i + 1) + ":");
            System.out.print("Enter credits: ");
            int credits = sc.nextInt();

            System.out.print("Enter grade point: ");
            double gradePoint = sc.nextDouble();

            subjects[i] = new Subject(credits, gradePoint);
        }

        GradeCalculator calculator = new CGPACalculator();
        double cgpa = calculator.calculateGradePoints(subjects);

        System.out.println("Your CGPA is: " + cgpa);

        sc.close();
    }
}