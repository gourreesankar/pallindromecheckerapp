// File: PalindromeCheckerApp.java
public class PalindromeCheckerApp {

    public static final String APP_NAME = "Palindrome Checker App";
    public static final String APP_VERSION = "1.0";

    public static void main(String[] args) {
        // UC1: Display welcome message
        displayWelcomeMessage();

        System.out.println("\nReady to process the next use case...");

        // UC2: Check hardcoded palindrome
        checkHardcodedPalindrome();
    }

    // UC1: Display application details
    public static void displayWelcomeMessage() {
        System.out.println("======================================");
        System.out.println("        " + APP_NAME);
        System.out.println("        Version: " + APP_VERSION);
        System.out.println("======================================");
        System.out.println("Welcome! This application checks if a string is a palindrome.");
    }

    // UC2: Check a hardcoded string for palindrome
    public static void checkHardcodedPalindrome() {
        String hardcoded = "madam"; // You can change this to any word
        String reversed = new StringBuilder(hardcoded).reverse().toString();

        if (hardcoded.equals(reversed)) {
            System.out.println("\nUC2 Result: \"" + hardcoded + "\" is a palindrome.");
        } else {
            System.out.println("\nUC2 Result: \"" + hardcoded + "\" is NOT a palindrome.");
        }
    }
}