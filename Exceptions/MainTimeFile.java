/*

Tim is working on a project where he needs to compare the contents of two binary files, file1.bin and file2.bin. 

Write a Java program that takes two 8-bit binary strings as input from the user, converts them to decimal, writes the decimal values to the respective files, reads the contents back using FileInputStream, and prints the binary strings along with their decimal values. Finally, the program should check if the contents of the two files are equal and print the result accordingly.
*/

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class MainTimeFile {

    // Convert 8-bit binary string to decimal
    public static int binaryToDecimal(String binary) {
        return Integer.parseInt(binary, 2);
    }

    // Check if two files have identical contents
    public static boolean areFilesEqual(String file1, String file2) throws IOException {
        FileInputStream fis1 = new FileInputStream(file1);
        FileInputStream fis2 = new FileInputStream(file2);

        int b1, b2;
        while (true) {
            b1 = fis1.read();
            b2 = fis2.read();

            if (b1 != b2) {
                fis1.close();
                fis2.close();
                return false;
            }

            if (b1 == -1 && b2 == -1) {
                break; // both files ended
            }
        }

        fis1.close();
        fis2.close();
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Read two 8-bit binary strings
            System.out.print("Enter first 8-bit binary string: ");
            String bin1 = sc.nextLine().trim();

            System.out.print("Enter second 8-bit binary string: ");
            String bin2 = sc.nextLine().trim();

            // Convert to decimal
            int dec1 = binaryToDecimal(bin1);
            int dec2 = binaryToDecimal(bin2);

            // Write decimal values to files
            FileOutputStream fos1 = new FileOutputStream("file1.bin");
            FileOutputStream fos2 = new FileOutputStream("file2.bin");

            fos1.write(dec1);
            fos2.write(dec2);

            fos1.close();
            fos2.close();

            // Read back using FileInputStream
            FileInputStream fis1 = new FileInputStream("file1.bin");
            FileInputStream fis2 = new FileInputStream("file2.bin");

            int readDec1 = fis1.read();
            int readDec2 = fis2.read();

            fis1.close();
            fis2.close();

            // Print results
            System.out.println("First Binary: " + bin1 + " -> Decimal: " + readDec1);
            System.out.println("Second Binary: " + bin2 + " -> Decimal: " + readDec2);

            // Compare file contents
            boolean same = areFilesEqual("file1.bin", "file2.bin");

            if (same) {
                System.out.println("The contents of both files are equal.");
            } else {
                System.out.println("The contents of both files are not equal.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter valid 8-bit binary strings.");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}