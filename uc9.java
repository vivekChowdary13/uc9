import java.util.Scanner;

public class uc9 {

    public static void main(String[] args) {

        // Create Scanner
        Scanner scanner = new Scanner(System.in);

        // Take input
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Check palindrome using recursion
        boolean isPalindrome = checkPalindrome(input, 0, input.length() - 1);

        // Display result
        if (isPalindrome) {
            System.out.println("The entered string \"" + input + "\" is a Palindrome.");
        } else {
            System.out.println("The entered string \"" + input + "\" is NOT a Palindrome.");
        }

        scanner.close();
    }

    // Recursive function
    public static boolean checkPalindrome(String str, int start, int end) {

        // Base condition
        if (start >= end) {
            return true;
        }

        // If mismatch
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }

        // Recursive call
        return checkPalindrome(str, start + 1, end - 1);
    }
}