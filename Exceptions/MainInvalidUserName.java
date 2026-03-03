/*
In a user registration system, there is a requirement to implement a username validation module. Users attempting to register must adhere to specific criteria for their usernames to be considered valid. 

Your task is to develop a program that takes user input for a desired username and validates it according to the following rules:

The username must not contain any spaces.
The username must be at least 5 characters long.

Implement a custom exception, InvalidUsernameException, to handle cases where the entered username does not meet the specified criteria.
*/


import java.io.BufferedReader;
import java.io.InputStreamReader;

// Custom Exception
class InvalidUsernameException extends Exception {
    public InvalidUsernameException(String message) {
        super(message);
    }
}

public class MainInvalidUserName {

    // Method to validate username
    public static void validateUsername(String username) throws InvalidUsernameException {
        if (username.contains(" ")) {
            throw new InvalidUsernameException("Username must not contain spaces.");
        }

        if (username.length() < 5) {
            throw new InvalidUsernameException("Username must be at least 5 characters long.");
        }
    }

    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String username = br.readLine();

            validateUsername(username);

            System.out.println("Username is valid.");

        } catch (InvalidUsernameException e) {
            System.out.println("Invalid username: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}