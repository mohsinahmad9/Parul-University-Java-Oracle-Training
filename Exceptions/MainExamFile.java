/*
Suppose you are building a program that calculates the average grade of a student based on their exam scores.

You want to use the ternary operator to determine whether the student has passed or failed the exam based on their average grade. If the average grade is greater than or equal to 60, the result is a pass. Otherwise, the result is a failure.

However, you want to handle the case where the user enters an invalid input for the exam scores by displaying an error message and prompting them to enter valid input.

*/
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MainExamFile {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try {
            System.out.print("Enter number of subjects: ");
            int n = Integer.parseInt(br.readLine().trim());

            if (n <= 0) {
                System.out.println("Please enter a valid number of subjects.");
                return;
            }

            int sum = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Enter score for subject " + (i + 1) + ": ");
                int score = Integer.parseInt(br.readLine().trim());

                if (score < 0 || score > 100) {
                    System.out.println("Please enter scores between 0 and 100.");
                    return;
                }

                sum += score;
            }

            double average = (double) sum / n;

            // Using ternary operator
            String result = (average >= 60) ? "Pass" : "Fail";

            System.out.println("Average grade: " + average);
            System.out.println("Result: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter only numeric values for scores.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}