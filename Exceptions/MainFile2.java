/*
John is a software developer working on a project that requires reading and displaying the contents of a file. He needs to write a Java program that uses FileInputStream to read the contents of a file and display them on the console. Help John by writing a program that accomplishes this task.
*/

import java.io.FileInputStream;
import java.io.IOException;
public class MainFile2 {
    public static void main(String[] args) {
        FileInputStream fis = null;
        try {
            // Change this path to your file path
            fis = new FileInputStream("input.txt");

            int data;
            while ((data = fis.read()) != -1) {
                // Convert byte to character and print
                System.out.print((char) data);
            }
        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        } finally {
            // Close the file stream
            try {
                if (fis != null) {
                    fis.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing the file.");
            }
        }
    }
}