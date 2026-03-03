/*Amy is tasked with creating a program that manages book details by storing them in files. 

The program should allow users to input book details such as title, author, and publisher, and then store this information in a file named sourcefile.txt. Once the details are stored, the program should copy the content from sourcefile.txt to another file named destinationfile.txt and display the copied content to the user.

Your task is to help Amy in writing the program to accomplish her task.
*/
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.IOException;

public class MainAmyFile {
    public static void main(String[] args) {
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

        try {
            // Take input from user
            System.out.print("Enter book title: ");
            String title = console.readLine();

            System.out.print("Enter author name: ");
            String author = console.readLine();

            System.out.print("Enter publisher name: ");
            String publisher = console.readLine();

            // Write to sourcefile.txt using character streams
            BufferedWriter writer = new BufferedWriter(new FileWriter("sourcefile.txt"));
            writer.write("Title: " + title);
            writer.newLine();
            writer.write("Author: " + author);
            writer.newLine();
            writer.write("Publisher: " + publisher);
            writer.newLine();
            writer.close();

            // Copy content from sourcefile.txt to destinationfile.txt
            BufferedReader reader = new BufferedReader(new FileReader("sourcefile.txt"));
            BufferedWriter writer2 = new BufferedWriter(new FileWriter("destinationfile.txt"));

            String line;
            while ((line = reader.readLine()) != null) {
                writer2.write(line);
                writer2.newLine();
            }

            reader.close();
            writer2.close();

            // Display the copied content
            System.out.println("\nContents of destinationfile.txt:");
            BufferedReader reader2 = new BufferedReader(new FileReader("destinationfile.txt"));
            while ((line = reader2.readLine()) != null) {
                System.out.println(line);
            }
            reader2.close();

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}