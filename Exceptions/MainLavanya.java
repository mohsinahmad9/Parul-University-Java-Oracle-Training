/*
Lavanya is building a train ticket booking assistant. The system asks the user to enter two inputs:

Train Number – must be exactly a 5-digit numeric number.
Journey Date – must be in the format dd/MM/yyyy.


Lavanya wants to validate each input separately using multi-try and multi-catch blocks.

If the train number is not a valid 5-digit numeric value, the program should throw a NumberFormatException.
If the date is not in the correct format, the program should throw an IllegalArgumentException.


Even if one input is invalid, the other should still be validated and reported accordingly.



Predefined Function Note:

You can use Java’s SimpleDateFormat class to parse and validate dates. Ensure to set setLenient(false) to strictly validate the date format.


*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;

public class MainLavanya {

    // Validate train number: must be exactly 5 digits
    public static void validateTrainNumber(String trainNo) {
        // Check numeric
        try {
            Integer.parseInt(trainNo);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Invalid train number. It must be numeric.");
        }

        // Check length
        if (trainNo.length() != 5) {
            throw new NumberFormatException("Invalid train number. It must be exactly 5 digits.");
        }

        System.out.println("Train number is valid.");
    }

    // Validate date: must be in dd/MM/yyyy format
    public static void validateDate(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false); // strict checking
            sdf.parse(dateStr);
            System.out.println("Journey date is valid.");
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid date format. Use dd/MM/yyyy.");
        }
    }

    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            // Read inputs
            String trainNo = br.readLine().trim();
            String journeyDate = br.readLine().trim();

            // First validation: Train number
            try {
                validateTrainNumber(trainNo);
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());
            }

            // Second validation: Date
            try {
                validateDate(journeyDate);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}