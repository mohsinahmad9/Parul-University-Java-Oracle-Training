/*
Sita is developing a program to manage student exam results. The program should allow users to input a student's name, marks in three subjects, and then calculate the average marks. It must store all this information in a file named result_source.txt.
After storing the data, the program should copy the content from result_source.txt to another file named result_destination.txt and display the copied content to the user.

Your task is to help Sita implement this functionality using character stream classes.
*/
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.IOException;

public class MainFile5 {
    public static void main(String[] args) {
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

        try {
            // Read input from user
            System.out.print("Enter student name: ");
            String name = console.readLine();

            System.out.print("Enter marks in subject 1: ");
            int m1 = Integer.parseInt(console.readLine());

            System.out.print("Enter marks in subject 2: ");
            int m2 = Integer.parseInt(console.readLine());

            System.out.print("Enter marks in subject 3: ");
            int m3 = Integer.parseInt(console.readLine());

            double average = (m1 + m2 + m3) / 3.0;

            // Write to result_source.txt using character streams
            BufferedWriter bw = new BufferedWriter(new FileWriter("result_source.txt"));
            bw.write("Student Name: " + name);
            bw.newLine();
            bw.write("Marks 1: " + m1);
            bw.newLine();
            bw.write("Marks 2: " + m2);
            bw.newLine();
            bw.write("Marks 3: " + m3);
            bw.newLine();
            bw.write("Average Marks: " + average);
            bw.newLine();
            bw.close();

            // Copy content from result_source.txt to result_destination.txt
            BufferedReader br = new BufferedReader(new FileReader("result_source.txt"));
            BufferedWriter bw2 = new BufferedWriter(new FileWriter("result_destination.txt"));

            String line;
            while ((line = br.readLine()) != null) {
                bw2.write(line);
                bw2.newLine();
            }

            br.close();
            bw2.close();

            // Display the copied content
            System.out.println("\nContents of result_destination.txt:");
            BufferedReader br2 = new BufferedReader(new FileReader("result_destination.txt"));
            while ((line = br2.readLine()) != null) {
                System.out.println(line);
            }
            br2.close();

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter numeric marks.");
        }
    }
}