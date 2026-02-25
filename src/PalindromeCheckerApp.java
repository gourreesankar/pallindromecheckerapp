// File: PalindromeCheckerApp.java
public class PalindromeCheckerApp {

    public static final String APP_NAME = "Palindrome Checker App";
    public static final String APP_VERSION = "1.0";

    public static void main(String[] args) {
        // UC1: Display welcome message
        displayWelcomeMessage();

        System.out.println("\nReady to process the next use case...");

        // UC2: Hardcoded palindrome
        checkHardcodedPalindrome();

        // UC3: Palindrome using string reverse loop
        checkPalindromeUsingReverseLoop();
    }

    // UC1: Display application details
    public static void displayWelcomeMessage() {
        System.out.println("======================================");
        System.out.println("        " + APP_NAME);
        System.out.println("        Version: " + APP_VERSION);
        System.out.println("======================================");
        System.out.println("Welcome! This application checks if a string is a palindrome.");
    }

    // UC2: Hardcoded palindrome
    public static void checkHardcodedPalindrome() {
        String hardcoded = "madam";
        String reversed = new StringBuilder(hardcoded).reverse().toString();

        if (hardcoded.equals(reversed)) {
            System.out.println("\nUC2 Result: \"" + hardcoded + "\" is a palindrome.");
        } else {
            System.out.println("\nUC2 Result: \"" + hardcoded + "\" is NOT a palindrome.");
        }
    }

    // UC3: Palindrome using string reverse loop
    public static void checkPalindromeUsingReverseLoop() {
        String original = "racecar"; // Hardcoded string, you can change
        String reversed = "";

        // Reverse string using loop
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i); // Build reversed string
        }

        // Compare original and reversed
        if (original.equals(reversed)) {
            System.out.println("\nUC3 Result: \"" + original + "\" is a palindrome.");
        } else {
            System.out.println("\nUC3 Result: \"" + original + "\" is NOT a palindrome.");
        }
    }
}