/*Richard is tasked with developing a program for analyzing text files. 
The program should prompt the user to input the content for a text file named textAnalyze.txt. Once the content is entered, the program should analyze the text file and display the following statistics: the number of characters, the number of lines, and the number of words present in the file.
Your task is to help Richard write the entire program to accomplish this task. 
*/

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.IOException;

public class MainFile6 {
    public static void main(String[] args) {
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

        try {
            // Step 1: Take input from user and write to file
            System.out.println("Enter text for the file (type 'END' on a new line to finish):");

            BufferedWriter writer = new BufferedWriter(new FileWriter("textAnalyze.txt"));

            String line;
            while (true) {
                line = console.readLine();
                if (line.equals("END")) {
                    break;
                }
                writer.write(line);
                writer.newLine();
            }
            writer.close();

            // Step 2: Read the file and analyze
            BufferedReader reader = new BufferedReader(new FileReader("textAnalyze.txt"));

            int charCount = 0;
            int wordCount = 0;
            int lineCount = 0;

            while ((line = reader.readLine()) != null) {
                lineCount++;

                // Count characters (including spaces, excluding newline)
                charCount += line.length();

                // Count words
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    String[] words = trimmed.split("\\s+");
                    wordCount += words.length;
                }
            }
            reader.close();

            // Step 3: Display results
            System.out.println("\nFile Analysis Result:");
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + charCount);

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}