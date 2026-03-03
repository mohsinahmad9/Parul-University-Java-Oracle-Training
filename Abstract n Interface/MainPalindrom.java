import java.util.Scanner;

// Interface
interface PalindromeChecker {
    boolean isPalindrome(String str);
}

// Implementation class
class StringPalindromeChecker implements PalindromeChecker {

    @Override
    public boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

// Main class
public class MainPalindrom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        PalindromeChecker checker = new StringPalindromeChecker();
        boolean result = checker.isPalindrome(input);

        if (result) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }

        sc.close();
    }
}