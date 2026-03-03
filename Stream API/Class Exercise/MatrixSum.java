Vinoth is developing a data aggregation module for a matrix-based analytics system. The system stores numerical data in a rectangular grid, where each cell contains an integer value. To quickly analyze the dataset, Vinoth needs to calculate the sum of all elements present in the grid using an efficient approach.
Write a Java program that reads a two-dimensional array of integers and computes the sum of all elements using the Java Stream API.

import java.util.*;
import java.util.stream.*;

public class MatrixSum {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scanner.nextInt();

        int[][] matrix = new int[rows][cols];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        // Stream-based sum calculation
        int totalSum = Arrays.stream(matrix)
                             .flatMapToInt(Arrays::stream)
                             .sum();

        System.out.println("Sum of all elements: " + totalSum);

        scanner.close();
    }
}