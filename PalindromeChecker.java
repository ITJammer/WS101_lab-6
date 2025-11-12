import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask user for a string
        System.out.print("Enter a string: ");
        String text = input.nextLine();
        input.close();

        // Remove spaces and convert to lowercase for accurate comparison
        String cleanText = text.replaceAll("\\s+", "").toLowerCase();

        // Reverse the string
        String reversed = new StringBuilder(cleanText).reverse().toString();

        // Check if palindrome
        if (cleanText.equals(reversed)) {
            System.out.println("\"" + text + "\" is a palindrome.");
        } else {
            System.out.println("\"" + text + "\" is not a palindrome.");
        }
    }
}