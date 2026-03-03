/*
Write a program to validate the email address and display suitable exceptions if there is any mistake.
Create 3 custom exceptions class as below
DotException
AtTheRateException
DomainException

A typical email address should have a " . " character, "@" character and also the domain name should be valid. Valid domain names for practice be 'in', 'com', 'net' or 'biz'. 

Display Invalid Dot usage, Invalid @ usage, or Invalid Domain message based on email id.

Get the email address from the user, validate the email by checking the above-mentioned criteria, and print the validity status of the input email address.

Input format :
The input contains the email to be validated

Output format :
Print Valid email address or Invalid email address along with the suitable exception.

Sample test cases :
Input 1 :
sample@gmail.com
Output 1 :
Valid email address
Input 2 :
sample@gmail.com.
Output 2 :
DotException: Invalid Dot usage
Invalid email address*/
import java.io.BufferedReader;
import java.io.InputStreamReader;

// Custom Exceptions
class DotException extends Exception {
    public DotException(String message) {
        super(message);
    }
}

class AtTheRateException extends Exception {
    public AtTheRateException(String message) {
        super(message);
    }
}

class DomainException extends Exception {
    public DomainException(String message) {
        super(message);
    }
}

public class MainCustomException4 {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String email = br.readLine().trim();

            validateEmail(email);
            System.out.println("Valid email address");

        } catch (DotException e) {
            System.out.println("DotException: " + e.getMessage());
            System.out.println("Invalid email address");
        } catch (AtTheRateException e) {
            System.out.println("AtTheRateException: " + e.getMessage());
            System.out.println("Invalid email address");
        } catch (DomainException e) {
            System.out.println("DomainException: " + e.getMessage());
            System.out.println("Invalid email address");
        } catch (Exception e) {
            System.out.println("Invalid email address");
        }
    }

    public static void validateEmail(String email)
            throws DotException, AtTheRateException, DomainException {

        // Check '@'
        if (!email.contains("@") || email.indexOf("@") != email.lastIndexOf("@")) {
            throw new AtTheRateException("Invalid @ usage");
        }

        // Check '.'
        if (!email.contains(".") || email.endsWith(".")) {
            throw new DotException("Invalid Dot usage");
        }

        // Check domain
        int lastDotIndex = email.lastIndexOf(".");
        if (lastDotIndex == -1 || lastDotIndex == email.length() - 1) {
            throw new DotException("Invalid Dot usage");
        }

        String domain = email.substring(lastDotIndex + 1);

        if (!(domain.equals("in") || domain.equals("com") || domain.equals("net") || domain.equals("biz"))) {
            throw new DomainException("Invalid Domain");
        }
    }
}